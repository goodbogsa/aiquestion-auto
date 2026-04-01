package org.example.gitaiauto.model.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.sql.Timestamp;


import org.example.gitaiauto.handler.JsonbTypeHandler;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 题目 实体类。
 *
 * @author zhentao-Liu
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("question")
public class Question implements Serializable {


    /**
     * id
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;

    /**
     * 标签列表（json 数组）
     */
    @Column(typeHandler = JsonbTypeHandler.class)
    private String tags;

    /**
     * 推荐答案
     */
    private String answer;

    /**
     * 创建用户 id
     */
    private Long userid;

    /**
     * 所属题库 id
     */
    private Long questionbankid;

    /**
     * 编辑时间
     */
    private Timestamp edittime;

    /**
     * 创建时间
     */
    private Timestamp createtime;

    /**
     * 更新时间
     */
    private Timestamp updatetime;

    /**
     * 是否删除
     */
    private Integer isdelete;

}
