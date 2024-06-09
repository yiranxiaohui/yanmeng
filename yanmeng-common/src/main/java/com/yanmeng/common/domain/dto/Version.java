package com.yanmeng.common.domain.dto;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString
@Builder
public class Version {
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
    private LocalDateTime updateTime;

    /**
     * 是否是最新版
     */
    private Boolean isLatest;
}
