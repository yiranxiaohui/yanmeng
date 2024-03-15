package com.yanmeng.generator.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 文章表 实体类。
 *
 * @author admin
 * @since 2024-03-06
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_article")
public class TArticle implements Serializable {

    /**
     * 文章ID
     */
    @Id
    private Long articleId;

    /**
     * 作者ID
     */
    private Long author;

    /**
     * 文章主题
     */
    private String theme;

    /**
     * 文章内容
     */
    private String content;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 最后编辑时间
     */
    private LocalDateTime lastTime;

}
