package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.MessageBaseService;
import com.yanmeng.common.base.service.SessionMessageBaseService;
import com.yanmeng.common.base.service.UserSessionBaseService;
import com.yanmeng.common.domain.dto.MessageDTO;
import com.yanmeng.common.domain.dto.UserVO;
import com.yanmeng.common.domain.entity.TMessage;
import com.yanmeng.common.domain.entity.TSessionMessage;
import com.yanmeng.common.domain.entity.TUserSession;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.mqtt.MQTT;
import com.yanmeng.framework.service.ChatSessionService;
import com.yanmeng.framework.service.MessageService;
import com.yanmeng.framework.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {
    private final SessionMessageBaseService sessionMessageBaseService;
    private final HttpServletRequest request;
    private final MessageBaseService messageBaseService;
    private final UserSessionBaseService userSessionBaseService;
    private final ChatSessionService chatSessionService;
    private final UserService userService;

    @Override
    @Transactional
    public void sendMessage(MessageDTO messageDTO) {
        Long userId = (Long) request.getAttribute("userId");
        Long messageId = SnowflakeUtils.createId();
        LocalDateTime localDateTime = LocalDateTime.now();
        TSessionMessage tSessionMessage = TSessionMessage.builder()
                .sessionId(messageDTO.getSessionId())
                .messageId(messageId)
                .sendTime(localDateTime)
                .build();
        sessionMessageBaseService.save(tSessionMessage);
        TMessage tMessage = TMessage.builder()
                .id(messageId)
                .sender(userId)
                .content(messageDTO.getContent())
                .sendTime(localDateTime)
                .isDel(false)
                .build();
        messageBaseService.save(tMessage);
        List<Long> userIdList = chatSessionService.getUserIdListBySessionId(messageDTO.getSessionId());
        messageDTO.setSender(userService.getUserVOByUserId(userId));
        messageDTO.setSendTime(localDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        for (Long id : userIdList) {
            new Thread(() -> MQTT.sendMessageToUser(messageDTO, id)).start();
        }
    }

    @Override
    public List<TSessionMessage> getMessageList(Long sessionId) {
        List<TSessionMessage> tSessionMessageList = sessionMessageBaseService.list(
                new QueryWrapper().eq("session_id", sessionId).orderBy("send_time", true));
        return tSessionMessageList;
    }
}
