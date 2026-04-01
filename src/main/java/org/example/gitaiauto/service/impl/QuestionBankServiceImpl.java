package org.example.gitaiauto.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.example.gitaiauto.mapper.QuestionBankMapper;
import org.example.gitaiauto.model.dto.questionbank.QuestionAddBankRequest;
import org.example.gitaiauto.model.entity.QuestionBank;
import org.example.gitaiauto.model.vo.QuestionBankVO;
import org.example.gitaiauto.service.QuestionBankService;
import org.example.gitaiauto.service.QuestionService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 题库 服务层实现。
 *
 * @author zhentao-Liu
 */
@Service
public class QuestionBankServiceImpl extends ServiceImpl<QuestionBankMapper, QuestionBank>  implements QuestionBankService {



    @Resource
    private QuestionService questionService;
    /**
     * 手动创建题库
     *
     * @param questionBank
     * @return
     */
    @Override
    public QuestionBank createQuestionBank(QuestionAddBankRequest questionBank,Long userid) {
        //单独进行当前用户的赋值,和手动id的生成
        QuestionBank questionBankResult = new QuestionBank();
        //id
        questionBankResult.setId(IdUtil.getSnowflake().nextId());;
        //其他值的赋予
        questionBankResult.setTitle(questionBank.getTitle());
        questionBankResult.setDescription(questionBank.getDescription());
        questionBankResult.setUserid(userid);

        //TODO 图片的选型
        //调用保存方法
        this.save(questionBankResult);
        return this.getById(questionBankResult.getId());
    }

    @Override
    public boolean updateQuestionBank(QuestionBank questionBank) {
        return this.updateById(questionBank);
    }

    @Override
    public boolean deleteQuestionBank(Long id) {
        return this.removeById(id);
    }

    @Override
    public List<QuestionBankVO> listQuestionBank() {
        List<QuestionBankVO> questionBanksList = new ArrayList<>();
        List<QuestionBank> questionBanks = this.list();
        if (CollUtil.isEmpty(questionBanks)) {
            return new ArrayList<>();
        }
        questionBanks.forEach(questionBank -> { questionBanksList.add(this.listQuestionBankWithQuestionById(questionBank.getId()));});
        return List.of();
    }

    @Override
    public List<QuestionBankVO> listQuestionBankByUserId(Long userId) {
        //没有传入id则根据当前登录用户id进行获取,传入id根据传入id获取
        List<QuestionBankVO> questionBanksList = new ArrayList<>();
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("userid", userId);
        List<QuestionBank> questionBanks = this.mapper.selectListByQuery(queryWrapper);
        questionBanks.forEach(questionBank -> {questionBanksList.add(this.listQuestionBankWithQuestionById(questionBank.getId()));});
        return questionBanksList;
    }


    @Override
    public QuestionBankVO listQuestionBankWithQuestionById(Long id) {
        QuestionBankVO questionBankVO = new QuestionBankVO();
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("id", id);
        QuestionBank questionBank = this.mapper.selectOneByQuery(queryWrapper);
        questionBankVO.setId(questionBank.getId());
        questionBankVO.setTitle(questionBank.getTitle());
        questionBankVO.setDescription(questionBank.getDescription());
        questionBankVO.setPicture(questionBank.getPicture());
        questionBankVO.setUserid(questionBank.getUserid());
        questionBankVO.setQuestions(questionService.listQuestionByBankId(id));
        return questionBankVO;
    }
}
