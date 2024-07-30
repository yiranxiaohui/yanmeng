package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.sql.Timestamp;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 搜题记录 实体类。
 *
 * @author admin
 * @since 2024-07-29
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_question_search")
public class TQuestionSearch implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    private Long id;

    /**
     * 图片地址
     */
    private String questionUrl;

    private String answer;

    private String question;

    /**
     * 创建时间
     */
    private Timestamp createTime;

}
