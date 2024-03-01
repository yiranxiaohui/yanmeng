package com.yanmeng.controller;

import com.yanmeng.framework.service.GPTService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
@Slf4j
public class GPTController {

    @Autowired
    private GPTService gptService;

    @PostMapping("/chat")
    public String chat(String userInput) {
        return gptService.chat(userInput);
    }
    @PostMapping("/clear")
    public String clearChat(){
        return gptService.clearChat();
    }
}