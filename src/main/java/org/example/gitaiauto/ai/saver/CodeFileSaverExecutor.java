package org.example.gitaiauto.ai.saver;
import org.example.gitaiauto.common.ErrorCode;
import org.example.gitaiauto.enums.QuestionEnums;
import org.example.gitaiauto.exception.BusinessException;

import java.io.File;

import static org.example.gitaiauto.enums.QuestionEnums.SIMPLE_QUESTION;

/**
 * 代码文件保存执行器
 * 根据代码生成类型执行相应的保存逻辑
 *
 * @author yupi
 */
public class CodeFileSaverExecutor {

    public static QuestionFileSaver questionFileSaver = new QuestionFileSaver();
  /**
     * 执行保存逻辑
     *
     * @param codeResult
     * @param questionType
     * @param appId
     * @return
     */
    public static File executeSaver(Object codeResult, QuestionEnums questionType, Long appId) {
        return switch (SIMPLE_QUESTION) {
            case SIMPLE_QUESTION -> questionFileSaver.saveCode(codeResult,questionType,appId);
            default -> throw new BusinessException(ErrorCode.SYSTEM_ERROR, "不支持问题的生成生成类型: " + questionType);
        };
    }
}

