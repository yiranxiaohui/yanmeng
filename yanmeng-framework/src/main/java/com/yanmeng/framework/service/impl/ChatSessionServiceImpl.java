package com.yanmeng.framework.service.impl;

import cn.hutool.core.date.DateTime;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.ChatSessionBaseService;
import com.yanmeng.common.base.service.SessionMessageBaseService;
import com.yanmeng.common.base.service.UserBaseService;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.SessionDTO;
import com.yanmeng.common.domain.dto.SessionMessageDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.TChatSession;
import com.yanmeng.common.domain.entity.TSessionMessage;
import com.yanmeng.common.domain.entity.TUser;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.domain.dto.UserSessionDTO;
import com.yanmeng.framework.mapper.UserMapper;
import com.yanmeng.framework.service.ChatSessionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.time.format.DateTimeFormatter;
import java.util.*;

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
        // 获取有关用户的会话列表，包括对方和我方
        List<TChatSession> sessionList = chatSessionBaseService.list(new QueryWrapper().eq("user_id", userId));
        sessionList.addAll(chatSessionBaseService.list(new QueryWrapper().eq("opposite_id", userId)));
        if(!ObjectUtils.isEmpty(sessionList)){
            List<SessionDTO> sessionDTOList = new ArrayList<>();
            sessionList.forEach(i -> {
                TUser tUser;
                if(Objects.equals(i.getUserId(), userId)) {
                    tUser = userBaseService.getOne(new QueryWrapper().eq("id", i.getOppositeId()));
                }else {
                    tUser = userBaseService.getOne(new QueryWrapper().eq("id", i.getUserId()));
                }
                UserDTO userDTO = UserMapper.INSTANCE.toUserDTO(tUser);
                // 获取会话
                SessionDTO sessionDTO = SessionDTO.builder().sessionId(i.getSessionId()).opposite(userDTO).build();
                TSessionMessage tSessionMessage = sessionMessageBaseService.getOne(new QueryWrapper()
                        .eq("session_id", i.getSessionId()).orderBy("send_time", false));
                if (!ObjectUtils.isEmpty(tSessionMessage)) {
                    String format = tSessionMessage.getSendTime().format(DateTimeFormatter.ofPattern("MM-dd HH:mm"));
                    SessionMessageDTO sessionMessageDTO = SessionMessageDTO.builder()
                            .content(tSessionMessage.getContent()).sendTime(format).build();
                    sessionDTO.setLatestMessage(sessionMessageDTO);
                }
                sessionDTOList.add(sessionDTO);
            });
            sessionDTOList.sort(Comparator.comparing(o -> {
                if(o.getLatestMessage() == null || o.getLatestMessage().getSendTime() == null){
                    return DateTime.now().toString();
                }
                return o.getLatestMessage().getSendTime();
            }));
            return sessionDTOList;
        }
        return null;
    }

    /**
     * 创建聊天会话
     * @param userSessionDTO 聊天会话信息
     */
    @Override
    @Transactional
    public Long chatSession(UserSessionDTO userSessionDTO) {
        TChatSession one = chatSessionBaseService.getOne(new QueryWrapper().eq("opposite_id", userSessionDTO.getOppositeId()).eq("user_id", userSessionDTO.getUserId()));
        TChatSession two = chatSessionBaseService.getOne(new QueryWrapper().eq("opposite_id", userSessionDTO.getUserId()).eq("user_id", userSessionDTO.getOppositeId()));
        if(ObjectUtils.isEmpty(one) && ObjectUtils.isEmpty(two)) {
            Long sessionId = SnowflakeUtils.createId();
            chatSessionBaseService.save(TChatSession.builder()
                            .sessionId(SnowflakeUtils.createId())
                            .userId(userSessionDTO.getUserId())
                            .oppositeId(userSessionDTO.getOppositeId())
                            .build());
            return sessionId;
        } else {
            return ObjectUtils.isEmpty(one) ? ObjectUtils.isEmpty(two) ? null : two.getSessionId() : one.getSessionId();
        }
    }
}
