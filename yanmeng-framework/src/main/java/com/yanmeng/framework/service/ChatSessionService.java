package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.SessionDTO;
import com.yanmeng.common.domain.entity.TChatSession;

import java.util.List;

public interface ChatSessionService {
    List<SessionDTO> getSessionList();

    void chatSession(TChatSession tChatSession);
}
