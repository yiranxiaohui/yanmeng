package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 课程视频 实体类。
 *
 * @author admin
 * @since 2024-08-17
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_course_video")
public class TCourseVideo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程视频id
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 课程视频名
     */
    private String courseVideo;

    /**
     * 课程地址
     */
    private String courseVideoUrl;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

}
