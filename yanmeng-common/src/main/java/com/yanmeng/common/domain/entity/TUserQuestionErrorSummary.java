package com.yanmeng.common.domain.entity;


import java.io.Serializable;
import java.util.Date;

import com.mybatisflex.annotation.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_user_question_error_summary")
public class TUserQuestionErrorSummary implements Serializable {
    /**
     * 用户ID
     */
    private Integer userId;

    /**
     * 题目类型
     */
    private String questionType;

    /**
     * 题目总结分析
     */
    private String questionSummary;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;


}