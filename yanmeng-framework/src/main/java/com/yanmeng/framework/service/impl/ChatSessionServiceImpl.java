package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.ChatSessionBaseService;
import com.yanmeng.common.base.service.SessionMessageBaseService;
import com.yanmeng.common.base.service.UserBaseService;
import com.yanmeng.common.domain.dto.SessionDTO;
import com.yanmeng.common.domain.dto.SessionMessageDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.TChatSession;
import com.yanmeng.common.domain.entity.TSessionMessage;
import com.yanmeng.common.domain.entity.TUser;
import com.yanmeng.common.mapstruct.mapper.UserMapper;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.ChatSessionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatSessionServiceImpl implements ChatSessionService {
    private final ChatSessionBaseService chatSessionBaseService;
    private final HttpServletRequest request;
    private final UserBaseService userBaseService;
    private final SessionMessageBaseService sessionMessageBaseService;
    @Override
    public List<SessionDTO> getSessionList() {
        Long userId = (Long) request.getAttribute("userId");
        List<TChatSession> sessionList = chatSessionBaseService.list(new QueryWrapper().eq("user_id", userId));
        if(!ObjectUtils.isEmpty(sessionList)){
            List<SessionDTO> sessionDTOList = new ArrayList<>();
            sessionList.forEach(i -> {
                TUser tUser = userBaseService.getOne(new QueryWrapper().eq("id", i.getOppositeId()));
                UserDTO userDTO = UserMapper.INSTANCE.toUserDTO(tUser);
                SessionDTO sessionDTO = SessionDTO.builder().sessionId(i.getSessionId()).opposite(userDTO).build();
                TSessionMessage tSessionMessage = sessionMessageBaseService.getOne(new QueryWrapper()
                        .eq("session_id", i.getSessionId()).orderBy("session_id", true));
                if (!ObjectUtils.isEmpty(tSessionMessage)) {
//                    if(tSessionMessage.getSendTime());
                    String format = tSessionMessage.getSendTime().format(DateTimeFormatter.ofPattern("MM-dd HH:mm"));
                    SessionMessageDTO sessionMessageDTO = SessionMessageDTO.builder()
                            .content(tSessionMessage.getContent()).sendTime(format).build();
                    sessionDTO.setLatestMessage(sessionMessageDTO);
                }
                sessionDTOList.add(sessionDTO);
            });
            return sessionDTOList;
        } else {
            return null;
        }
    }

    /**
     * 创建聊天会话
     * @param tChatSession 聊天会话信息
     */
    @Override
    @Transactional
    public void chatSession(TChatSession tChatSession) {
        if(!chatSessionBaseService.exists(
                new QueryWrapper()
                        .eq("user_id", tChatSession.getUserId())
                        .eq("opposite_id", tChatSession.getOppositeId()))
        ) {
            tChatSession.setSessionId(SnowflakeUtils.createId());
            chatSessionBaseService.save(tChatSession);
            chatSessionBaseService.save(TChatSession.builder()
                            .sessionId(SnowflakeUtils.createId())
                            .userId(tChatSession.getOppositeId())
                            .oppositeId(tChatSession.getUserId())
                            .build());
        }
    }
}
