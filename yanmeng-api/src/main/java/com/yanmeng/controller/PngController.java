package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "测试接口")
        public class PngController {

    @GetMapping("/ping")
    public Result<String> ping() {
        return Result.ok("pong");
    }

}
