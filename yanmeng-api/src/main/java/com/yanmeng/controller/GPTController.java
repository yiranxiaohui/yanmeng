package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.ChatImageRequestDTO;
import com.yanmeng.common.domain.dto.StreamResponse;
import com.yanmeng.common.domain.entity.TAiSearch;
import com.yanmeng.common.domain.entity.TQuestionSearch;
import com.yanmeng.framework.service.GPTService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ai")
@Slf4j
@Tag(name = "AI接口")
@CrossOrigin
@RequiredArgsConstructor
public class GPTController {

    private final GPTService gptService;

    @PostMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chat(@RequestBody Map<String, String> request) {
        String userInput = request.get("userInput");
        return gptService.chat(userInput);
    }

    @PostMapping("/clear")
    public Mono<String> clearChat() {
        return gptService.clearChat();
    }

    @PostMapping(value = "/image", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chatWithImage(@RequestBody ChatImageRequestDTO chatImageRequest) {
        return gptService.chatWithImage(chatImageRequest);
    }
    @GetMapping(value = "/getMyChatWithImage")
    public Result<List<TQuestionSearch>> getMyChatWithImage() {
        List<TQuestionSearch> TQuestionSearchAll = gptService.getMyChatWithImage();
        return Result.ok(Status.SUCCESS, TQuestionSearchAll);
    }

    @PostMapping(value = "/search", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chatWithSearch(@RequestBody Map<String, String> request) {
        return gptService.chatWithSearch(request.get("userInput"));
    }
    @GetMapping(value = "/getMyChatWithSearch")
    public Result<List<TAiSearch>> getMyChatWithSearch() {
        List<TAiSearch> TAiSearchAll = gptService.getMyChatWithSearch();
        return Result.ok(Status.SUCCESS, TAiSearchAll);
    }
}