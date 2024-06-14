package com.yanmeng.common.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.mybatisflex.annotation.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ArticleDTO {
    /**
     * 文章ID
     */
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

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
     * 最后编辑时间
     */
    private LocalDateTime lastTime;

    /**
     * 喜欢数
     */
    private Integer likeNum;

    /**
     * 评论数
     */
    private Integer discussNum;
}
