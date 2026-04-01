package org.example.gitaiauto.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.example.gitaiauto.mapper.QuestionMapper;
import org.example.gitaiauto.model.entity.Question;
import org.example.gitaiauto.service.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 题目 服务层实现。
 *
 * @author zhentao-Liu
 */
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question>  implements QuestionService {

    @Override
    public List<Question> listQuestionByBankId(Long questionBankId) {
        // 查询用户是否存在
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("questionbankid", questionBankId);
        List<Question> questions = this.mapper.selectListByQuery(queryWrapper);
        //根据题库信息查询所有的题目信息
        return questions;
    }
}
