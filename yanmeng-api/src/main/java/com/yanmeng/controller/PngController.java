package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PngController {

    @GetMapping("/ping")
    public Result<String> ping() {
        return Result.ok("pong");
    }

}
