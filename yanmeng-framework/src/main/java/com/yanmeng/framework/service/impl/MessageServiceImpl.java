package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.MessageBaseService;
import com.yanmeng.common.base.service.SessionMessageBaseService;
import com.yanmeng.common.domain.dto.MessageDTO;
import com.yanmeng.common.domain.entity.TMessage;
import com.yanmeng.common.domain.entity.TSessionMessage;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.MessageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static io.lettuce.core.pubsub.PubSubOutput.Type.message;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {
    private final SessionMessageBaseService sessionMessageBaseService;
    private final HttpServletRequest request;
    private final MessageBaseService messageBaseService;

    @Override
    @Transactional
    public void sendMessage(MessageDTO messageDTO) {
        Long userId = (Long) request.getAttribute("userId");
        Long messageId = SnowflakeUtils.createId();
        TSessionMessage tSessionMessage = TSessionMessage.builder()
                .id(SnowflakeUtils.createId())
                .sessionId(messageDTO.getSessionId())
                .messageId(messageId)
                .sendTime(LocalDateTime.now())
                .build();
        sessionMessageBaseService.save(tSessionMessage);
        TMessage tMessage = TMessage.builder()
                .id(messageId)
                .sender(userId)
                .content(messageDTO.getContent())
                .sendTime(LocalDateTime.now())
                .isDel(false)
                .build();
        messageBaseService.save(tMessage);
    }

    @Override
    public List<TSessionMessage> getMessageList(Long sessionId) {
        List<TSessionMessage> tSessionMessageList = sessionMessageBaseService.list(
                new QueryWrapper().eq("session_id", sessionId).orderBy("send_time", true));
        return tSessionMessageList;
    }
}
