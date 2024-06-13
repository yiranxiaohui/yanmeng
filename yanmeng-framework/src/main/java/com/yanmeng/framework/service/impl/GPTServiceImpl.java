package com.yanmeng.framework.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

@Service
@Slf4j
public class GPTServiceImpl implements GPTService {

    @Resource
    private final GPTConfig gptConfig;
    private final HttpServletRequest request;

    private final Map<Long, List<Map<String, String>>> userConversations = new ConcurrentHashMap<>();
    private final Map<Long, Integer> userChatFlags = new ConcurrentHashMap<>();
    private final String prompt = Prompt.ENGLISH.toString();
    private final WebClient webClient;

    public GPTServiceImpl(GPTConfig gptConfig, HttpServletRequest request, WebClient.Builder webClientBuilder) {
        this.gptConfig = gptConfig;
        this.request = request;
        this.webClient = webClientBuilder.baseUrl(gptConfig.getChatEndpoint()).build();
    }

    @Override
    public Flux<String> chat(String txt) {
        Long userId = (Long) request.getAttribute("userId");
        String apiKey = gptConfig.getApiKey();
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("model", gptConfig.getMode());

        userConversations.putIfAbsent(userId, new ArrayList<>());
        userChatFlags.putIfAbsent(userId, 0);

        // 添加当前用户的消息到对话历史记录
        List<Map<String, String>> conversationHistory = userConversations.get(userId);
        int chatFlag = userChatFlags.get(userId);

        conversationHistory.add(new HashMap<String, String>() {{
            put("role", "user");
            put("content", chatFlag == 0 ? prompt + txt : txt);
        }});

        userChatFlags.put(userId, 1);
        paramMap.put("messages", conversationHistory);

        return webClient.post()
                .header("Authorization", apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(paramMap)
                .accept(MediaType.APPLICATION_NDJSON)
                .retrieve()
                .bodyToFlux(String.class)
                .doOnNext(response -> {
                    log.info("Received response: {}", response);
                })
                .flatMap(response -> {
                    try {
                        JSONObject jsonObject = JSONUtil.parseObj(response);
                        JSONArray choices = jsonObject.getJSONArray("choices");
                        JSONObject result = choices.get(0, JSONObject.class, Boolean.TRUE);
                        JSONObject message = result.getJSONObject("message");

                        // 将API的回复添加到对话历史记录中，以便在下一次请求时使用
                        conversationHistory.add(new HashMap<String, String>() {{
                            put("role", "system");
                            put("content", message.getStr("content"));
                        }});
                        String content = message.getStr("content");
                        log.info(content);

                        return Flux.fromStream(content.chars().mapToObj(c -> String.valueOf((char) c)));  // 将内容按字符拆分成Flux
                    } catch (Exception e) {
                        log.error("Error parsing response", e);
                        return Flux.just("解析响应时出现错误");
                    }
                })
                .onErrorResume(WebClientResponseException.class, e -> {
                    log.error("WebClientResponseException: Status {}, Body {}", e.getRawStatusCode(), e.getResponseBodyAsString(), e);
                    return Flux.just("出现了异常：" + e.getMessage());
                })
                .onErrorResume(Exception.class, e -> {
                    log.error("Exception: ", e);
                    return Flux.just("出现了异常：" + e.getMessage());
                });
    }

    @Override
    public Mono<String> clearChat() {
        try {
            Long userId = (Long) request.getAttribute("userId");
            userConversations.remove(userId); // 清空特定用户的对话历史记录
            userChatFlags.remove(userId);
            return Mono.just("对话已清空");
        } catch (Exception e) {
            return Mono.just("出现了异常");
        }
    }
}
