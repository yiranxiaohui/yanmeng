package com.yanmeng.framework.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.yanmeng.common.domain.Prompt;
import com.yanmeng.framework.config.GPTConfig;
import com.yanmeng.framework.service.GPTService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class GPTServiceImpl implements GPTService {

    @Resource
    private final GPTConfig gptConfig;

    private final List<Map<String, String>> conversationHistory = new ArrayList<>();
    private int chat_flag=0;
    private final String prompt = Prompt.ENGLISH.toString();

    private final WebClient webClient;

    public GPTServiceImpl(GPTConfig gptConfig, WebClient.Builder webClientBuilder) {
        this.gptConfig = gptConfig;
        this.webClient = webClientBuilder.baseUrl(gptConfig.getChatEndpoint()).build();
    }

    public Flux<String> chat(String txt) {
        String apiKey = gptConfig.getApiKey();
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("model", gptConfig.getMode());

        // 添加当前用户的消息到对话历史记录
        conversationHistory.add(new HashMap<String, String>() {{
            put("role", "user");
            put("content", chat_flag == 0 ? prompt + txt : txt);
        }});
        chat_flag = 1;
        paramMap.put("messages", conversationHistory);

        return webClient.post()
                .header("Authorization", apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(paramMap)
                .retrieve()
                .bodyToFlux(String.class)
                .doOnNext(response -> log.info("Received response: {}", response))
                .map(response -> {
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
                        return message.getStr("content");
                    } catch (Exception e) {
                        log.error("Error parsing response", e);
                        return "解析响应时出现错误";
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
            conversationHistory.clear(); // 清空对话历史记录
            chat_flag = 0;
            return Mono.just("对话已清空");
        } catch (Exception e) {
            return Mono.just("出现了异常");
        }
    }

}
