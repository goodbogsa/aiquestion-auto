package org.example.gitaiauto.ai.corn;

import org.example.gitaiauto.ai.inter.AiCodeGeneratorService;
import org.example.gitaiauto.ai.parser.QuestionParseExecutor;
import org.example.gitaiauto.ai.saver.CodeFileSaverExecutor;
import org.example.gitaiauto.common.ErrorCode;
import org.example.gitaiauto.enums.QuestionEnums;
import org.example.gitaiauto.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.io.File;

@Slf4j
@Component
public class AiCodeGeneratorFacade {

    @Autowired
    private AiCodeGeneratorServiceFactory aiCodeGeneratorServiceFactory;

    @Autowired
    private AiCodeGeneratorService aiCodeGeneratorService;

    @Autowired
    private QuestionParseExecutor questionParseExecutor;



    /**
     * 统一入口：根据类型生成并保存代码
     *
     * @param userMessage     用户提示词
     * @param questionEnums 生成类型
     * @return 保存的目录
     */
    public Flux<String> generateAndSaveCode(String userMessage, QuestionEnums questionEnums, Long appId) {
        aiCodeGeneratorService = aiCodeGeneratorServiceFactory.getAiCodeGeneratorService(appId);
        if (questionEnums == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "生成类型为空");
        }
        return switch (questionEnums) {
            case SIMPLE_QUESTION -> {
                Flux<String> result = aiCodeGeneratorService.generateQuestion(userMessage);
                yield processCodeStream(result, QuestionEnums.SIMPLE_QUESTION, appId);
            }
            default -> {
                throw new BusinessException(ErrorCode.SYSTEM_ERROR, "没有传入问题类型");
            }
        };}

        /**
         * 通用流式代码处理方法
         *
         * @param codeStream    代码流
         * @param questionEnums 代码生成类型
         * @return 流式响应
         */
        private Flux<String> processCodeStream(Flux<String> codeStream, QuestionEnums questionEnums, Long appId) {
            StringBuilder codeBuilder = new StringBuilder();
            return codeStream.doOnNext(chunk -> {
                // 实时收集代码片段
                codeBuilder.append(chunk);
            }).doOnComplete(() -> {
                // 流式返回完成后保存代码
                String completeCode = codeBuilder.toString();
                Object o = questionParseExecutor.executeSaver(completeCode, questionEnums, appId);
                // 使用执行器保存代码
                File savedDir = CodeFileSaverExecutor.executeSaver(completeCode, questionEnums, appId);
            });
        }
    }

    
