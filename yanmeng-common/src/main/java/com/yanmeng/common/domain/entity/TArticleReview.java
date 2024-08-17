package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 文章评论表 实体类。
 *
 * @author admin
 * @since 2024-08-17
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_article_review")
public class TArticleReview implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Id
    private Long id;

    /**
     * 文章ID
     */
    private Long articleId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 评论ID
     */
    private Long reviewId;

}
