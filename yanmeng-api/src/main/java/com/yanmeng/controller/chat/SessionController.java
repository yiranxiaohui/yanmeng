package com.yanmeng.controller.chat;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.entity.TChatSession;
import com.yanmeng.framework.service.ChatSessionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/chat/session")
@RequiredArgsConstructor
@Slf4j
public class SessionController {
    private final ChatSessionService chatSessionService;

    @GetMapping("/list")
    public Result<List<TChatSession>> getSessionList() {
        List<TChatSession> sessionList = chatSessionService.getSessionList();
        return Result.ok("获取成功！", sessionList);
    }

    @PostMapping("/create")
    public Result<String> createSession(TChatSession tChatSession) {
        chatSessionService.chatSession(tChatSession);
        return Result.ok("创建成功！");
    }
}
