package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.MessageDTO;

public interface MessageService {
    void sendMessage(MessageDTO messageDTO);
}
