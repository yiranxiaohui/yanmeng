package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.ChatSessionBaseService;
import com.yanmeng.common.domain.entity.TChatSession;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.ChatSessionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatSessionServiceImpl implements ChatSessionService {
    private final ChatSessionBaseService chatSessionBaseService;
    private final HttpServletRequest request;
    @Override
    public List<TChatSession> getSessionList() {
        Long userId = (Long) request.getAttribute("userId");
        List<TChatSession> sessionList = chatSessionBaseService.list(new QueryWrapper().eq("accepter_id", userId));
        List<TChatSession> senderList = chatSessionBaseService.list(new QueryWrapper().eq("sender_id", userId));
        sessionList.addAll(senderList);
        return sessionList;
    }

    /**
     * 创建聊天会话
     * @param tChatSession 聊天会话信息
     */
    @Override
    public void chatSession(TChatSession tChatSession) {
        if(!chatSessionBaseService.exists(
                new QueryWrapper()
                        .eq("accepter_id", tChatSession.getAccepterId())
                        .eq("sender_id", tChatSession.getSenderId()))
        ) {
            tChatSession.setSessionId(SnowflakeUtils.createId());
            chatSessionBaseService.save(tChatSession);
        }
    }
}
