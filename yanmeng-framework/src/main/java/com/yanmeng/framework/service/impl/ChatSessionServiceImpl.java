package com.yanmeng.framework.service.impl;

import cn.hutool.core.date.DateTime;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.SessionDTO;
import com.yanmeng.common.domain.dto.SessionMessageDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.dto.UserVO;
import com.yanmeng.common.domain.entity.*;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.domain.dto.UserSessionDTO;
import com.yanmeng.framework.mapper.MessageMapper;
import com.yanmeng.framework.mapper.UserMapper;
import com.yanmeng.framework.service.ChatSessionService;
import com.yanmeng.framework.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import javax.management.Query;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ChatSessionServiceImpl implements ChatSessionService {
    private final ChatSessionBaseService chatSessionBaseService;
    private final HttpServletRequest request;
    private final UserBaseService userBaseService;
    private final UserService userService;
    private final SessionMessageBaseService sessionMessageBaseService;
    private final UserSessionBaseService userSessionBaseService;
    private final MessageBaseService messageBaseService;

    @Override
    public List<SessionDTO> getSessionListByUserId() {
        List<TUserSession> userSessionList = getUserSessionList();
        if(!ObjectUtils.isEmpty(userSessionList)){
            List<SessionDTO> sessionDTOList = new ArrayList<>();
            userSessionList.forEach(i -> {
                UserDTO userDTO = userService.getUserDTO(i.getUserId());
                QueryWrapper queryWrapper = new QueryWrapper().eq("session_id", i.getSessionId()).orderBy("send_time", true).limit(1);
                TSessionMessage tSessionMessage = sessionMessageBaseService.getOne(queryWrapper);
                TMessage tMessage = null;
                SessionDTO sessionDTO = null;
                if (!ObjectUtils.isEmpty(tSessionMessage)){
                    tMessage = messageBaseService.getById(tSessionMessage.getMessageId());
                    String format = tMessage.getSendTime().format(DateTimeFormatter.ofPattern("MM-dd HH:mm"));
                    sessionDTO = SessionDTO.builder().sessionId(
                            i.getSessionId()).user(userDTO).latestMessage(
                            SessionMessageDTO.builder()
                                    .content(tMessage.getContent())
                                    .sendTime(format)
                                    .build()
                    ).build();
                }
                sessionDTOList.add(sessionDTO);
            });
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
    public Long createSession(UserSessionDTO userSessionDTO) {
        List<Long> userList = userSessionDTO.getUserList();
        if(CollectionUtils.isEmpty(userList)) throw new GlobalException(Status.CREATESESSIONERROR);;
        Long sessionId = isExistSession(userList);
        if(sessionId != null) return sessionId;
        Long finalSessionId = SnowflakeUtils.createId();
        userList.forEach(userId -> {
            TUserSession tUserSession = TUserSession.builder().userId(userId).sessionId(finalSessionId).createTime(LocalDateTime.now()).build();
            userSessionBaseService.save(tUserSession);
        });
        return finalSessionId;
    }

    @Override
    public List<UserVO> getUserListBySessionId(Long sessionId) {
        return List.of();
    }

    @Override
    public List<Long> getUserIdListBySessionId(Long sessionId) {
        List<TUserSession> userSessionList = getUserSessionListBySessionId(sessionId);
        if(!CollectionUtils.isEmpty(userSessionList)){
            return userSessionList.stream().map(TUserSession::getUserId).toList();
        }
        return List.of();
    }

    public Long isExistSession(List<Long> userList) {
        if (CollectionUtils.isEmpty(userList)) return null;
        if (userList.size() != 2) return null;
        QueryWrapper query = new QueryWrapper().select("a1.session_id AS session_id")
                .from("t_user_session").as("a1")
                .join("t_user_session").as("a2")
                .on("a1.session_id = a2.session_id");
        query.where("a1.user_id = " + userList.get(0)).and("a2.user_id = " + userList.get(1));
        TUserSession tUserSession = userSessionBaseService.getOne(query);
        if(ObjectUtils.isEmpty(tUserSession)) return null;
        else return tUserSession.getSessionId();
    }

    /**
     * 获取该用户所有会话下，具有相同会话的所有用户
     * @return 所有用户
     */
    public List<TUserSession> getUserSessionList() {
        // 获取用户ID
        Long userId = userService.getUserId();
        // 子查询，获取该用户的所有会话
        QueryWrapper query1 = new QueryWrapper().select("session_id").from("t_user_session").eq("user_id", userId);
        // 获取所有会话的所有用户，不包括自己
        QueryWrapper query2 = new QueryWrapper().in("session_id", query1).notIn("user_id", userId);
        // 返回所有用户会话列表
        return userSessionBaseService.list(query2);
    }

    /**
     * 获取该会话下的其他用户列表
     * @param sessionId 会话ID
     * @return 其他用户列表
     */
    public List<TUserSession> getUserSessionListBySessionId(Long sessionId) {
        // 获取用户ID
        Long userId = userService.getUserId();
        // 获取该会话下的其他用户，不包括自己
        QueryWrapper queryWrapper = new QueryWrapper().eq("session_id", sessionId).notIn("user_id", userId);
        // 返回其他用户列表
        return userSessionBaseService.list(queryWrapper);
    }


}
