package com.yanmeng.controller;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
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

    @GetMapping("/info")
    public Result<UserArticleDTO> getArticleInfo(@RequestParam("articleId") @JsonSerialize(using = ToStringSerializer.class) Long articleId){
        UserArticleDTO userArticleDTO = articleService.getInfo(articleId);
        return Result.ok(Status.SUCCESS, userArticleDTO);
    }

    @GetMapping("/recommend/list")
    public Result<String> getArticleRecommend() {
        articleService.getRecommendList();
        return Result.ok();
    }

}
