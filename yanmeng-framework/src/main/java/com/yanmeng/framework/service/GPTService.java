package com.yanmeng.framework.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface GPTService {

    Flux<String> chat(String txt);
    Mono<String> clearChat();
}
