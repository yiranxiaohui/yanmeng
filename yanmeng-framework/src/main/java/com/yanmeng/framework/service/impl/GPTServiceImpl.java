package com.yanmeng.framework.service.impl;


import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.yanmeng.common.base.mapper.TQuestionSearchMapper;
import com.yanmeng.common.domain.Prompt;
import com.yanmeng.common.domain.dto.ChatImageRequestDTO;
import com.yanmeng.common.domain.entity.TQuestionSearch;
import com.yanmeng.framework.config.GPTConfig;
import com.yanmeng.framework.service.GPTService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class GPTServiceImpl implements GPTService {

    @Autowired
    private TQuestionSearchMapper tQuestionSearchMapper;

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
    //Request JSON: {"messages":[{"content":[{"type":"text","text":"这是什么？"},{"type":"image_url","image_url":{"url":"https://yanmengoss.oss-cn-shenzhen.aliyuncs.com/1721819386423*广式菜品.jpg"}}],"role":"user"}],"model":"gpt-4-vision-preview","stream":true,"max_tokens":300}
    @Override
    public Flux<String> chatWithImage(ChatImageRequestDTO chatImageRequest) {

        Long userId = (Long) request.getAttribute("userId");
        // 检查必需参数
        if (userId == null) {
            return Flux.error(new IllegalArgumentException("User ID is missing in the request"));
        }
        if (chatImageRequest == null || chatImageRequest.getPrompt() == null || chatImageRequest.getQuestionUrl() == null) {
            return Flux.error(new IllegalArgumentException("ChatImageRequest or its required fields are null"));
        }
        TQuestionSearch tQuestionSearch = new TQuestionSearch();
        tQuestionSearch.setId(userId);
        tQuestionSearch.setQuestion(chatImageRequest.getPrompt());
        tQuestionSearch.setQuestionUrl(chatImageRequest.getQuestionUrl());
        tQuestionSearch.setCreateTime(new Timestamp(System.currentTimeMillis()));

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("model", "gpt-4-vision-preview");
        paramMap.put("stream", true); // 启用流式输出
        JSONArray messages = new JSONArray();

        // 创建用户消息
        JSONObject userMessage = new JSONObject();
        userMessage.put("role", "user");

        JSONArray contentArray = new JSONArray();

        // 添加文本内容
        JSONObject textContent = new JSONObject();
        textContent.put("type", "text");
        textContent.put("text", chatImageRequest.getPrompt());
        contentArray.put(textContent);

        // 添加图片 URL 内容
        JSONObject imageUrlContent = new JSONObject();
        imageUrlContent.put("type", "image_url");
        imageUrlContent.put("image_url", new org.json.JSONObject().put("url",chatImageRequest.getQuestionUrl()));
        contentArray.put(imageUrlContent);

        userMessage.put("content", contentArray);
        messages.put(userMessage);

        paramMap.put("messages", messages);
        paramMap.put("max_tokens", 1024);

        String paramMapString = new org.json.JSONObject(paramMap).toString();
        // 打印请求 JSON 以进行调试
        log.info("Request JSON: {}", paramMapString);

        StringBuilder answer = new StringBuilder();

        return webClient.post()
                .uri(gptConfig.getChatEndpoint())
                .accept(MediaType.TEXT_EVENT_STREAM) //接收text/event-stream流的数据
                .accept(MediaType.APPLICATION_NDJSON)
                .header("Authorization", gptConfig.getApiKey())
                .header("Content-Type", "application/json")
                .bodyValue(paramMapString)
                .retrieve()
                .bodyToFlux(String.class)
                .map(s -> {
                    if (!Objects.equals(s, "[DONE]")) {
                        try {
                            JSONObject jo = JSON.parseObject(s).getJSONArray("choices").getJSONObject(0).getJSONObject("delta");
                            String content = jo.getString("content");
                            log.info(content);
                            if (content != null) {
                                answer.append(content);
                                 //拼接字符串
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
                .doFinally(signalType -> {
                    log.info("完成");
                    //插入数据库
                    tQuestionSearch.setAnswer(answer.toString());
                    tQuestionSearchMapper.insert(tQuestionSearch);
                }); //请求完成后;
    }
}
