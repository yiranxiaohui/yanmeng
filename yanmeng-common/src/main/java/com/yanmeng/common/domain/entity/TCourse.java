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
 * 课程表 实体类。
 *
 * @author admin
 * @since 2024-06-26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_course")
public class TCourse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程ID
     */
    @Id
    private Long id;

    /**
     * 课程标题
     */
    private String title;

    /**
     * 课程简介
     */
    private String description;

    /**
     * 视频封面地址
     */
    private String cover;

    /**
     * 课程地址
     */
    private String url;

    /**
     * 上传时间
     */
    private LocalDateTime uploadTime;

    /**
     * 最后更新时间
     */
    private LocalDateTime updateTime;

}
