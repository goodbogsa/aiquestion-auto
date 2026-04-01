package org.example.gitaiauto.ai.parser;
import org.example.gitaiauto.common.ErrorCode;
import org.example.gitaiauto.enums.QuestionEnums;
import org.example.gitaiauto.exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static org.example.gitaiauto.enums.QuestionEnums.SIMPLE_QUESTION;

/**
 * 代码文件保存执行器
 * 根据代码生成类型执行相应的保存逻辑
 *
 * @author yupi
 */
@Component
public class QuestionParseExecutor {

    @Autowired
    public QuestionSimpleParse questionSimpleParse ;
  /**
     * 执行保存逻辑
     *
     * @param codeResult
     * @param questionType
     * @param appId
     * @return
     */
    public  Object executeSaver(String codeResult, QuestionEnums questionType, Long appId) {
        return switch (SIMPLE_QUESTION) {
            case SIMPLE_QUESTION -> this.questionSimpleParse.parseQuestionInsertDB(codeResult,appId);
            default -> throw new BusinessException(ErrorCode.SYSTEM_ERROR, "不支持问题的生成生成类型: " + questionType);
        };
    }
}

