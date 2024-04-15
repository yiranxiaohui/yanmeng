package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.framework.service.GPTService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
@Slf4j
@Tag(name = "AI接口")
@CrossOrigin
@RequiredArgsConstructor
public class GPTController {
    private final GPTService gptService;

    @PostMapping("/chat")
    public Result<String> chat(String userInput) {
        return Result.ok(gptService.chat(userInput));
    }
    @PostMapping("/clear")
    public String clearChat(){
        return gptService.clearChat();
    }
}