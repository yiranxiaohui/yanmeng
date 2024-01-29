package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.entity.dto.ChatDTO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

/**
 * DATETIME: 2024/1/25 15:40
 * USER: admin
 **/
@RestController()
@RequestMapping("/chat")
@Slf4j
public class ChatController {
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
        return Result.ok(Status.SUCCESS.getMsg(), new ChatDTO("你好啊"));
    }

}
