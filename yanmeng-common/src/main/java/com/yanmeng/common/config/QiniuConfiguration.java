package com.yanmeng.common.config;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * DATETIME: 2023/12/16 21:39
 * USER: admin
 **/
@Configuration
@Data
@NoArgsConstructor
public class QiniuConfiguration {
    @Value("${safety.qiniu.accessKey}")
    private String accessKey;
    @Value("${safety.qiniu.secretKey}")
    private String secretKey;
}
