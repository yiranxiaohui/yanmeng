package com.yanmeng.controller.chat;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.SessionDTO;
import com.yanmeng.common.domain.entity.TChatSession;
import com.yanmeng.common.domain.entity.TUserSession;
import com.yanmeng.framework.domain.dto.UserSessionDTO;
import com.yanmeng.framework.service.ChatSessionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat/session")
@RequiredArgsConstructor
@Slf4j
public class SessionController {
    private final ChatSessionService chatSessionService;

    @GetMapping("/list")
    public Result<List<SessionDTO>> getSessionList() {
        List<SessionDTO> sessionList = chatSessionService.getSessionListByUserId();
        return Result.ok("获取成功！", sessionList);
    }

    @PostMapping("/create")
    public Result<UserSessionDTO> createSession(@RequestBody UserSessionDTO userSessionDTO) {
        Long sessionId = chatSessionService.createSession(userSessionDTO);
        return Result.ok("创建成功！", UserSessionDTO.builder().sessionId(sessionId).build());
    }
}
