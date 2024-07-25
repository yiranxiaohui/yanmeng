package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * 用户表 实体类。
 *
 * @author admin
 * @since 2024-06-26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_question_search")
public class TQuestionSearch implements Serializable {

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户ID
     */
    private String question;
    /**
     * 问题URL
     */
    private String questionUrl;
    /**
     * gpt回答
     */
    private String answer;
    /**
     * 创建时间
     */
    private Timestamp createTime;
}
