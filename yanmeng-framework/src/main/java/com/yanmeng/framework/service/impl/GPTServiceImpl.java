package com.yanmeng.framework.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.yanmeng.common.domain.Prompt;
import com.yanmeng.framework.config.GPTConfig;
import com.yanmeng.framework.service.GPTService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class GPTServiceImpl implements GPTService {

    @Resource
    private final GPTConfig gptConfig;
    private final HttpServletRequest request;
    private final WebClient webClient;

    private final Map<Long, List<Map<String, String>>> userConversations = new ConcurrentHashMap<>();
    private final Map<Long, Integer> userChatFlags = new ConcurrentHashMap<>();
    private final String prompt = Prompt.ENGLISH.toString();

    public GPTServiceImpl(GPTConfig gptConfig, HttpServletRequest request, WebClient.Builder webClientBuilder) {
        this.gptConfig = gptConfig;
        this.request = request;
        this.webClient = webClientBuilder.baseUrl(gptConfig.getChatEndpoint()).build();
    }

    @Override
    public Flux<String> chat(String txt) {
        Long userId = (Long) request.getAttribute("userId");

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("model", gptConfig.getMode());
        paramMap.put("stream", true);

        userConversations.putIfAbsent(userId, new ArrayList<>());
        userChatFlags.putIfAbsent(userId, 0);

        List<Map<String, String>> conversationHistory = userConversations.get(userId);
        int chatFlag = userChatFlags.get(userId);

        conversationHistory.add(new HashMap<String, String>() {{
            put("role", "user");
            put("content", chatFlag == 0 ? prompt + txt : txt);
        }});

        userChatFlags.put(userId, 1);
        paramMap.put("messages", conversationHistory);

        return webClient.post()
                .uri(gptConfig.getChatEndpoint())
                .accept(MediaType.TEXT_EVENT_STREAM) //接收text/event-stream流的数据
                .accept(MediaType.APPLICATION_NDJSON)
                .header("Authorization", gptConfig.getApiKey())
                .header("Content-Type", "application/json")
                .bodyValue(paramMap)
                .retrieve()
                .bodyToFlux(String.class)
                .map(s -> {
                    if (!Objects.equals(s, "[DONE]")) {
                        try{
                            JSONObject jo = JSON.parseObject(s).getJSONArray("choices").getJSONObject(0).getJSONObject("delta");
                            String content = jo.getString("content");
//                        log.info(content);
                            if(content != null){
                                return content;
                            }
                        } catch (Exception ignored) {
                        }

                    }
                    return "";
                })
                .onErrorResume(WebClientResponseException.class, e -> {
                    log.error("WebClientResponseException: Status {}, Body {}", e.getRawStatusCode(), e.getResponseBodyAsString(), e);
                    return Flux.just("出现了异常：" + e.getMessage());
                })
                .onErrorResume(Exception.class, e -> {
                    log.error("Exception: ", e);
                    return Flux.just("出现了异常：" + e.getMessage());
                })
                .doFinally(signalType -> log.info("完成")); //请求完成后;
    }

    @Override
    public Mono<String> clearChat() {
        try {
            Long userId = (Long) request.getAttribute("userId");
            userConversations.remove(userId);
            userChatFlags.remove(userId);
            return Mono.just("对话已清空");
        } catch (Exception e) {
            return Mono.just("出现了异常");
        }
    }
}
