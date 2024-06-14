package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.framework.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/article")
public class ArticleController {
    private final ArticleService articleService;

    @PostMapping("/like/{articleId}")
    public Result<String> articleLike(@PathVariable("articleId") Long articleId){
        articleService.like(articleId);
        return Result.ok();
    }

}
