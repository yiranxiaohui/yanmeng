package com.yanmeng.common.domain.dto;

import lombok.Data;

import java.util.List;

@Data
public class ChatResponseDTO {

    private String sessionId; // 会话ID
    private String content; // API回应
    private List<String> docs;

}
