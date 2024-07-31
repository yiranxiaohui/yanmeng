package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.MessageDTO;
import com.yanmeng.common.domain.entity.TSessionMessage;

import java.util.List;

public interface MessageService {
    void sendMessage(MessageDTO messageDTO);

    List<TSessionMessage> getMessageList(Long sessionId);
}
