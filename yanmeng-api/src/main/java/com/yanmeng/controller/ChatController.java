package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.ChatDTO;
import com.yanmeng.common.domain.dto.ChatImageRequestDTO;
import com.yanmeng.common.domain.dto.ChatRequestDTO;
import com.yanmeng.common.domain.dto.ChatResponseDTO;
import com.yanmeng.framework.service.ChatService;
import com.yanmeng.framework.service.GPTService;
import com.yanmeng.socket.WebSocket;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import reactor.core.Disposable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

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
    private final ChatService chatService;

    @GetMapping("/quiz")
    public Result<String> getChatSocketMessage(@RequestParam("q") String q) throws InterruptedException {
        Long userId = (Long) request.getAttribute("userId");
        Flux<String> chat = gptService.chat(q);
        Object lock = new Object();
        synchronized (lock) {
            WebSocket.sendMessage(""+userId, "START");
            chat.subscribe(message -> {
//                System.out.println("message = " + message);
                WebSocket.sendMessage(""+userId, message);
            },(error) -> {
                log.error("出现错误{}", error.toString());
            },() -> {
                WebSocket.sendMessage(""+userId, "END");
                synchronized(lock){
                    lock.notify();
                }
            });
            lock.wait();
        }
        return Result.ok();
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

//    @PostMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
//    public Flux<String> chat(@RequestBody Map<String, String> request) {
//        String userInput = request.get("userInput");
//        return gptService.chat(userInput)
//                .flatMap(response -> Flux.create(sink -> {
//                    char[] chars = response.toCharArray();
//                    for (char c : chars) {
//                        sink.next(String.valueOf(c));
//                        try {
//                            Thread.sleep(100);  // 控制发送字符的间隔时间
//                        } catch (InterruptedException e) {
//                            sink.error(e);
//                        }
//                    }
//                    sink.complete();
//                }));
//    }

    @PostMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chat(@RequestBody Map<String, String> request) {
        String userInput = request.get("userInput");
        return gptService.chat(userInput)
                .delayElements(Duration.ofMillis(10));//控制流式响应延迟时间
    }


    @PostMapping("/clear")
    public Mono<String> clearChat() {
        return gptService.clearChat();
    }

    /**
     * 报考助教
     * @param chatRequestDTO
     * @return
     */
    @PostMapping("/database")
    public Result<ChatResponseDTO> chat(@RequestBody ChatRequestDTO chatRequestDTO) {

        String sessionId = chatRequestDTO.getSessionId(); // 前端应该传递会话ID
        if (sessionId == null || sessionId.isEmpty()) {
            sessionId = UUID.randomUUID().toString(); // 利用UUID生成新的会话ID
        }

        ChatResponseDTO response = chatService.chatWithDatabase(sessionId, chatRequestDTO.getContent());

        return Result.ok(Status.SUCCESS, response);
    }

    /**
     *
     * @param q
     * @return
     * @throws InterruptedException
     */
    @PostMapping("/quiz/search")
    public Result<String> getChatWithSearchSocketMessage(@RequestParam("q") String q) throws InterruptedException {
        Long userId = (Long) request.getAttribute("userId");
        Flux<String> chat = gptService.chatWithSearch(q);
        Object lock = new Object();
        synchronized (lock) {
            WebSocket.sendMessage(""+userId, "START");
            chat.subscribe(message -> {
                System.out.println("message = " + message);
                WebSocket.sendMessage(""+userId, message);
            },(error) -> {
                log.error("出现错误{}", error.toString());
            },() -> {
                WebSocket.sendMessage(""+userId, "END");
                synchronized(lock){
                    lock.notify();
                }
            });
            lock.wait();
        }
        return Result.ok();
    }
    /**
     *
     * @param chatImageRequest
     * @return
     * @throws InterruptedException
     */
    @PostMapping("/quiz/image")
    public Result<String> getChatWithImageSocketMessage(@RequestBody ChatImageRequestDTO chatImageRequest) throws InterruptedException {
        Long userId = (Long) request.getAttribute("userId");
        Flux<String> chat = gptService.chatWithImage(chatImageRequest);
        Object lock = new Object();
        synchronized (lock) {
            WebSocket.sendMessage(""+userId, "START");
            chat.subscribe(message -> {
//                System.out.println("message = " + message);
                WebSocket.sendMessage(""+userId, message);
            },(error) -> {
                log.error("出现错误{}", error.toString());
            },() -> {
                WebSocket.sendMessage(""+userId, "END");
                synchronized(lock){
                    lock.notify();
                }
            });
            lock.wait();
        }
        return Result.ok();
    }
}
