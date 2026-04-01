package org.example.gitaiauto.controller;

import com.mybatisflex.core.paginate.Page;
import org.example.gitaiauto.model.entity.Question;
import org.example.gitaiauto.service.QuestionService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * 题目 控制层。
 *
 * @author zhentao-Liu
 */
@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    /**
     * 保存题目。
     *
     * @param question 题目
     * @return {@code true} 保存成功，{@code false} 保存失败
     */
    @PostMapping("save")
    public boolean save(@RequestBody Question question) {
        return questionService.save(question);
    }

    /**
     * 根据主键删除题目。
     *
     * @param id 主键
     * @return {@code true} 删除成功，{@code false} 删除失败
     */
    @DeleteMapping("remove/{id}")
    public boolean remove(@PathVariable Long id) {
        return questionService.removeById(id);
    }

    /**
     * 根据主键更新题目。
     *
     * @param question 题目
     * @return {@code true} 更新成功，{@code false} 更新失败
     */
    @PutMapping("update")
    public boolean update(@RequestBody Question question) {
        return questionService.updateById(question);
    }

    /**
     * 查询所有题目。
     *
     * @return 所有数据
     */
    @GetMapping("list")
    public List<Question> list() {
        return questionService.list();
    }

    /**
     * 根据主键获取题目。
     *
     * @param id 题目主键
     * @return 题目详情
     */
    @GetMapping("getInfo/{id}")
    public Question getInfo(@PathVariable Long id) {
        return questionService.getById(id);
    }

    /**
     * 分页查询题目。
     *
     * @param page 分页对象
     * @return 分页对象
     */
    @GetMapping("page")
    public Page<Question> page(Page<Question> page) {
        return questionService.page(page);
    }

}
