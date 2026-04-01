package org.example.gitaiauto.controller;

import com.mybatisflex.core.paginate.Page;
import org.example.gitaiauto.model.dto.questionbank.QuestionAddBankRequest;
import org.example.gitaiauto.model.entity.QuestionBank;
import org.example.gitaiauto.model.vo.QuestionBankVO;
import org.example.gitaiauto.service.QuestionBankService;
import org.example.gitaiauto.service.QuestionUserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * 题库 控制层。
 *
 * @author zhentao-Liu
 */
@RestController
@RequestMapping("/questionBank")
public class QuestionBankController {

    @Autowired
    private QuestionBankService questionBankService;

    @Autowired
    private QuestionUserService questionUserService;

    /**
     * 保存题库。
     *
     * @param questionBank 题库
     * @return {@code true} 保存成功，{@code false} 保存失败
     */
    @PostMapping("save")
    public QuestionBank save(@RequestBody QuestionAddBankRequest questionBank,HttpServletRequest request) {
        Long userId = questionUserService.getLoginUser(request).getId();
        return questionBankService.createQuestionBank(questionBank,userId);
    }
    /**
     * 根据主键删除题库。
     *
     * @param id 主键
     * @return {@code true} 删除成功，{@code false} 删除失败
     */
    @DeleteMapping("remove/{id}")
    public boolean remove(@PathVariable Long id) {
        return questionBankService.removeById(id);
    }

    /**
     * 根据主键更新题库。
     *
     * @param questionBank 题库
     * @return {@code true} 更新成功，{@code false} 更新失败
     */
    @PutMapping("update")
    public boolean update(@RequestBody QuestionBank questionBank) {
        return questionBankService.updateById(questionBank);
    }

    /**
     * 查询所有题库。
     *
     * @return 所有数据
     */
    @GetMapping("list")
    public List<QuestionBankVO> list() {
        return questionBankService.listQuestionBank();
    }

    /**
     * 根据主键获取题库。
     *
     * @param id 题库主键
     * @return 题库详情
     */
    @GetMapping("getInfo/{id}")
    public QuestionBankVO getInfo(@PathVariable Long id) {
        return questionBankService.listQuestionBankWithQuestionById(id);
    }

    /**
     * 分页查询题库。
     *
     * @param page 分页对象
     * @return 分页对象
     */
    @GetMapping("page")
    public Page<QuestionBank> page(Page<QuestionBank> page) {
        return questionBankService.page(page);
    }




    @GetMapping("listQuestionBankByUserId")
    public List<QuestionBankVO> listQuestionBankByUserId(@RequestParam long userId) {
//        if (userId == null){
//            userId = questionUserService.getLoginUser(request).getId();
//        }
        return questionBankService.listQuestionBankByUserId(userId);
    }
}
