package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 搜题记录 实体类。
 *
 * @author admin
 * @since 2024-07-31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_ai_search")
public class TAiSearch implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    private Long id;

    /**
     * 问题
     */
    private String question;

    /**
     * 回答
     */
    private String answer;

    /**
     * 创建时间
     */
    private Timestamp createTime;

}
