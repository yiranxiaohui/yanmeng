package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.sql.Timestamp;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *  实体类。
 *
 * @author admin
 * @since 2024-06-26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_user_question_error_summary")
public class TUserQuestionErrorSummary implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer userId;

    private String questionType;

    private Timestamp createTime;

    private Timestamp updateTime;

    private String questionSummary;

}
