package org.example.gitaiauto.ai.parser;

import org.example.gitaiauto.mapper.QuestionMapper;
import org.example.gitaiauto.model.dto.questionbank.QuestionAddBankRequest;
import org.example.gitaiauto.model.entity.Question;
import org.example.gitaiauto.model.entity.QuestionBank;
import org.example.gitaiauto.model.vo.QuestionBankVO;
import org.example.gitaiauto.service.QuestionBankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 简单问题解析器
 */
@Component
public class QuestionSimpleParse extends QuestionParseTemplate<QuestionBankVO> {
    @Autowired
    private QuestionBankService questionBankService;

    @Autowired
    private QuestionMapper questionMapper;

    private static final Pattern BANK_PATTERN = Pattern.compile(
            "#<bank-start>\\s*<bank-title>(.*?)</bank-title>\\s*<bank-describ>(.*?)</bank-describ>\\s*<bank-pic>(.*?)</bank-pic>",
            Pattern.DOTALL);
    // 提取题目
    private static final Pattern QUESTION_PATTERN = Pattern.compile(
            "#<question-start>\\s*<titlte>(.*?)</titlte>\\s*<content>(.*?)</content>\\s*<tag>(.*?)</tag>\\s*<answer>(.*?)</answer>\\s*#<question-end>",
            Pattern.DOTALL);

    /**
     * 解析问题并插入数据库
     *
     * @param result
     * @return
     */
    @Override
    public QuestionBankVO parseQuestionInsertDB(String result,Long userId) {
        Long questionBankId = null;
        Matcher bankMatcher = BANK_PATTERN.matcher(result);
        if (bankMatcher.find()) {
            //题库新增逻辑
            QuestionAddBankRequest bank = new QuestionAddBankRequest();
            bank.setTitle(bankMatcher.group(1).trim());
            bank.setDescription(bankMatcher.group(2).trim());
            bank.setPicture(bankMatcher.group(3).trim());
            QuestionBank questionBank = this.questionBankService.createQuestionBank(bank, userId);
            questionBankId = questionBank.getId();

            //题目新增逻辑
            Matcher questionMatcher = QUESTION_PATTERN.matcher(result);
            List<Question> questionList = new ArrayList<>();
            while (questionMatcher.find()) {
                Question q = new Question();
                q.setTitle(questionMatcher.group(1).trim());
                q.setContent(questionMatcher.group(2).trim());
                q.setTags(questionMatcher.group(3).trim());
                q.setAnswer(questionMatcher.group(4).trim());
                q.setQuestionbankid(questionBankId);
                q.setUserid(userId);
                q.setEdittime(new Timestamp(System.currentTimeMillis()));
                q.setCreatetime(new Timestamp(System.currentTimeMillis()));
                q.setUpdatetime(new Timestamp(System.currentTimeMillis()));
                q.setIsdelete(0);
                questionList.add(q);
                this.questionMapper.insert(q);
                questionList.add(q);
            }
            QuestionBankVO questionBankVO = new QuestionBankVO();
            questionBankVO.setId(questionBankId);
            questionBankVO.setTitle(bank.getTitle());
            questionBankVO.setDescription(bank.getDescription());
            questionBankVO.setPicture(bank.getPicture());
            questionBankVO.setUserid(userId);
            questionBankVO.setQuestions(questionList);
            return questionBankVO;
        }
        return null;
    }
}