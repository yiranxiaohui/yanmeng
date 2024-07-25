package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.ChatImageRequestDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface GPTService {

    Flux<String> chat(String txt);
    Mono<String> clearChat();

    Flux<String> chatWithImage(ChatImageRequestDTO chatImageRequest);
}
