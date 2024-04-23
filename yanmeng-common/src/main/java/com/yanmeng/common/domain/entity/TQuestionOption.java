package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 题目选项表 实体类。
 *
 * @author admin
 * @since 2024-04-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_question_option")
public class TQuestionOption implements Serializable {

    /**
     * 选项ID
     */
    @Id
    private Long id;

    /**
     * 题目ID
     */
    private Long questionId;

    /**
     * 选项内容
     */
    private String content;

    /**
     * 是否为正确答案
     */
    private Boolean isCorrect;

}
