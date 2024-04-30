package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.ChatResponseDTO;

public interface ChatService {
    ChatResponseDTO
    chatWithDatabase(String sessionId, String userQuery);
}
