package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.ChatImageRequestDTO;
import com.yanmeng.common.domain.dto.StreamResponse;
import com.yanmeng.common.domain.entity.TAiSearch;
import com.yanmeng.common.domain.entity.TQuestionSearch;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface GPTService {

    Flux<String> chat(String txt);

    Mono<String> clearChat();

    Flux<String> chatWithImage(ChatImageRequestDTO chatImageRequest);

    Flux<String> chatWithSearch(String userInput);

    List<TQuestionSearch> getMyChatWithImage();

    List<TAiSearch> getMyChatWithSearch();
}
