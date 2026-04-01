package org.example.gitaiauto.controller;


import cn.hutool.json.JSONUtil;
import org.example.gitaiauto.ai.corn.AiCodeGeneratorFacade;
import org.example.gitaiauto.model.entity.QuestionUser;
import org.example.gitaiauto.service.AiService;
import org.example.gitaiauto.service.QuestionUserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiController {
    @Resource
    private AiService aiService;
    @Resource
    private QuestionUserService questionUserService;
    @Autowired
    private AiCodeGeneratorFacade aiCodeGeneratorFacade;

    @GetMapping("/genarateQuestion")
    public Flux<ServerSentEvent<String>> chatToGenCode(@RequestParam String message, HttpServletRequest  request) {
        QuestionUser loginUser = questionUserService.getLoginUser(request);
        final Flux<String> contentFlux = aiService.chatToGenCode(message, loginUser);
        //执行文件的保存操作
        return contentFlux
                .map(chunk -> {
                    // 将内容包装成JSON对象
                    Map<String, String> wrapper = Map.of("d", chunk);
                    String jsonData = JSONUtil.toJsonStr(wrapper);
                    return ServerSentEvent.<String>builder()
                            .data(jsonData)
                            .build();
                })
                .concatWith(Mono.just(
                        // 发送结束事件
                        ServerSentEvent.<String>builder()
                                .event("done")
                                .data("")
                                .build()
                ));
    }
}
