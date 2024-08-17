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
 * APP版本表 实体类。
 *
 * @author admin
 * @since 2024-08-17
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_app_version")
public class TAppVersion implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 版本ID
     */
    @Id
    private Long id;

    /**
     * 版本号
     */
    private String version;

    /**
     * 更新内容
     */
    private String content;

    /**
     * 上传时间
     */
    private LocalDateTime uploadTime;

}
