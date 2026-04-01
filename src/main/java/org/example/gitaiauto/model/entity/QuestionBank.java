package org.example.gitaiauto.model.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.sql.Timestamp;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 题库 实体类。
 *
 * @author zhentao-Liu
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("question_bank")
public class QuestionBank implements Serializable {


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
