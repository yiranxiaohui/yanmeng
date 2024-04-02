package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.ChatDTO;
import com.yanmeng.framework.service.GPTService;
import com.yanmeng.socket.WebSocket;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

/**
 * DATETIME: 2024/1/25 15:40
 * USER: admin
 **/
@RestController()
@RequestMapping("/chat")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "聊天接口")
public class ChatController {

    private final HttpServletRequest request;
    private final GPTService gptService;

    @GetMapping("/quiz")
    public void getChatSocketMessage(@RequestParam("q") String q){
        Long userId = (Long) request.getAttribute("userId");
        String reply = gptService.chat(q);
        WebSocket.sendMessage(""+userId, "START");
        WebSocket.sendMessage(""+userId, reply);
//        WebSocket.sendMessage(""+userId, "你好啊，");
//        WebSocket.sendMessage(""+userId, "在干嘛！");
//        WebSocket.sendMessage(""+userId, "别回我！");
        WebSocket.sendMessage(""+userId, "END");
    }

    @GetMapping("/sse")
    public SseEmitter getSseEmitter(){
        log.info("--->");
        SseEmitter sseEmitter = new SseEmitter();
        try {
            sseEmitter.send(SseEmitter.event().id("[START]").data("开始！"));
            sseEmitter.send(SseEmitter.event().id("[DATA]").data("你好啊，"));
            sseEmitter.send(SseEmitter.event().id("[DATA]").data("在干嘛呢？"));
            sseEmitter.send(SseEmitter.event().id("[END]").data("结束！"));
        } catch (IOException e) {
            sseEmitter.completeWithError(e);
        }
        sseEmitter.complete();
        return sseEmitter;
    }

    @GetMapping("")
    public Result<ChatDTO> getChatMessage(String q){
        log.info(q);
        String reply = gptService.chat(q);
        return Result.ok(Status.SUCCESS.getMsg(), new ChatDTO(reply));
    }
}
