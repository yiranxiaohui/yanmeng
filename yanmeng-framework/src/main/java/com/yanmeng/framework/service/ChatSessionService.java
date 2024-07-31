package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.SessionDTO;
import com.yanmeng.framework.domain.dto.UserSessionDTO;

import java.util.List;

public interface ChatSessionService {
    List<SessionDTO> getSessionList();

    Long chatSession(UserSessionDTO tChatSession);
}
