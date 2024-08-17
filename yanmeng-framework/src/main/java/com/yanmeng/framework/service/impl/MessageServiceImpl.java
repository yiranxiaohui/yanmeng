package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.SessionMessageBaseService;
import com.yanmeng.common.domain.dto.MessageDTO;
import com.yanmeng.common.domain.entity.TSessionMessage;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.MessageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {
    private final SessionMessageBaseService sessionMessageBaseService;
    private final HttpServletRequest request;

    @Override
    @Transactional
    public void sendMessage(MessageDTO messageDTO) {
        Long userId = (Long) request.getAttribute("userId");
        TSessionMessage tSessionMessage = TSessionMessage.builder()
                .id(SnowflakeUtils.createId())
                .sessionId(messageDTO.getSessionId())
                .sender(userId)
                .content(messageDTO.getContent())
                .sendTime(LocalDateTime.now())
                .isDel(false)
                .build();
        sessionMessageBaseService.save(tSessionMessage);

    }

    @Override
    public List<TSessionMessage> getMessageList(Long sessionId) {
        List<TSessionMessage> tSessionMessageList = sessionMessageBaseService.list(
                new QueryWrapper().eq("session_id", sessionId).orderBy("send_time", true));
        return tSessionMessageList;
    }
}
