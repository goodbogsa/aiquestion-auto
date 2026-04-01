package org.example.gitaiauto.service.impl;

import cn.hutool.core.util.StrUtil;
import org.example.gitaiauto.ai.corn.AiCodeGeneratorFacade;
import org.example.gitaiauto.ai.corn.AiCodeGeneratorServiceFactory;
import org.example.gitaiauto.ai.inter.AiCodeGeneratorService;
import org.example.gitaiauto.common.ErrorCode;
import org.example.gitaiauto.enums.QuestionEnums;
import org.example.gitaiauto.exception.ThrowUtils;
import org.example.gitaiauto.model.entity.QuestionUser;
import org.example.gitaiauto.service.AiService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;


@Service
public class AiServiceImpl implements AiService {

    @Autowired
    private AiCodeGeneratorServiceFactory aiCodeGeneratorServiceFactory;

    private AiCodeGeneratorService aiCodeGeneratorService;

    @Resource
    private AiCodeGeneratorFacade aiCodeGeneratorFacade;
    @Override
    public Flux<String> chatToGenCode(String message, QuestionUser loginUser) {
        aiCodeGeneratorService = aiCodeGeneratorServiceFactory.getAiCodeGeneratorService(loginUser.getId());
        //直接用用户id作为ai的唯一appid,message不可以为空
        ThrowUtils.throwIf(StrUtil.isBlank(message), ErrorCode.PARAMS_ERROR, "用户消息不能为空");
        //这里先直接调用处理下看下结果
        Flux<String> generateQuestion = aiCodeGeneratorFacade.generateAndSaveCode(message, QuestionEnums.SIMPLE_QUESTION, loginUser.getId());
        generateQuestion.subscribe(System.out::println);
        return generateQuestion;
    }
}
