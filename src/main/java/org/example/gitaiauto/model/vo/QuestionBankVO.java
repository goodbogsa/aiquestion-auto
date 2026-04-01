package org.example.gitaiauto.model.vo;

import org.example.gitaiauto.model.entity.Question;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class QuestionBankVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 描述
     */
    private String description;

    /**
     * 图片
     */
    private String picture;

    /**
     * 创建用户 id
     */
    private Long userid;

    /**
     * 题目信息
     */
    private List<Question> questions;


}
