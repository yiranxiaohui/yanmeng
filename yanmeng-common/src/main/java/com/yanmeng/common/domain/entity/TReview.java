package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 评论表 实体类。
 *
 * @author admin
 * @since 2024-09-11
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_review")
public class TReview implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 评论ID
     */
    @Id
    private Long id;

    /**
     * 内容
     */
    private String content;

    /**
     * 时间
     */
    private LocalDateTime time;

    /**
     * 是否删除
     */
    private Boolean isDel;

}
