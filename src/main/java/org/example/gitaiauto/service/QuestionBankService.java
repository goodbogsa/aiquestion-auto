package org.example.gitaiauto.service;

import com.mybatisflex.core.service.IService;
import org.example.gitaiauto.model.dto.questionbank.QuestionAddBankRequest;
import org.example.gitaiauto.model.entity.QuestionBank;
import org.example.gitaiauto.model.vo.QuestionBankVO;

import java.util.List;

/**
 * 题库 服务层。
 *
 * @author zhentao-Liu
 */
public interface QuestionBankService extends IService<QuestionBank> {
    public QuestionBank createQuestionBank(QuestionAddBankRequest questionBank,Long userId);

    public boolean updateQuestionBank(QuestionBank questionBank);

    public boolean deleteQuestionBank(Long id);

    /**
     * 获取所有题库(管理员可以操作)
     * @return
     */
    public List<QuestionBankVO> listQuestionBank();

    /**
     * 获取所有题库(查看自己创建的题库,包括题目)
     * @return
     */
    public List<QuestionBankVO> listQuestionBankByUserId(Long userId);


    /**
     * 根据id获取所有题库下的题目展示(管理员可以操作)
     * @return
     */
    public QuestionBankVO listQuestionBankWithQuestionById(Long id);

}
