package com.yanmeng.crawler.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.crawler.service.SchoolCrawlerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/crawler")
public class SchoolCrawlerController {
    private final SchoolCrawlerService schoolService;

    @PostMapping("")
    public Result<String> start(){
        schoolService.start();
        return Result.ok();
    }
}
