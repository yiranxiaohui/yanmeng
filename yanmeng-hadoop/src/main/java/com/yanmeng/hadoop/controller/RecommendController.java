package com.yanmeng.hadoop.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.hadoop.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/article")
public class RecommendController {
    private final ArticleService articleService;

    @GetMapping("/recommend")
    public Result<String> getArticleList() {
        articleService.getArticleList();
        return Result.ok();
    }


}
