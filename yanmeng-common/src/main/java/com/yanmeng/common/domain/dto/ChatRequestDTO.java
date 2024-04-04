package com.yanmeng.common.domain.dto;

import lombok.Data;

@Data
public class ChatRequestDTO {
    private String sessionId; // 会话ID
    private String content; // 问题
}
