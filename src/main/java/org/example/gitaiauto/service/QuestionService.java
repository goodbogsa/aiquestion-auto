package org.example.gitaiauto.service;

import com.mybatisflex.core.service.IService;
import org.example.gitaiauto.model.entity.Question;

import java.util.List;

/**
 * 题目 服务层。
 *
 * @author zhentao-Liu
 */
public interface QuestionService extends IService<Question> {
    /**
     * 通过题库id获取题目列表
     *
     * @param questionBankId
     * @return
     */
    List<Question> listQuestionByBankId(Long questionBankId);
}
