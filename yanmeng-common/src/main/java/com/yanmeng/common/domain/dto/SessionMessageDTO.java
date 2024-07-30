package com.yanmeng.common.domain.dto;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

@Data
@Slf4j
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SessionMessageDTO {

    /**
     * 消息内容
     */
    private String content;

    /**
     * 发送时间
     */
    private String sendTime;
}
