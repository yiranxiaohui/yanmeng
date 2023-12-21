package com.yiran.yanmeng.controller;

import com.yiran.yanmeng.response.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PngController {

    @GetMapping("/ping")
    public Result<String> ping() {
        return Result.ok("pong");
    }

}
