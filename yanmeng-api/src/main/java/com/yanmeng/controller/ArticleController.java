package com.yanmeng.controller;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.framework.domain.dto.ArticleReviewDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
import com.yanmeng.framework.service.ArticleService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/article")
public class ArticleController {
    private final ArticleService articleService;
    private final HttpServletRequest request;

    @PostMapping("/like/{articleId}")
    public Result<String> articleLike(@PathVariable("articleId") Long articleId){
        Long userId = (Long) request.getAttribute("userId");
        articleService.like(articleId, userId);
        return Result.ok();
    }

    @GetMapping("/list")
    public Result<List<ArticleDTO>> getArticleList() {
        List<ArticleDTO> articleList = articleService.getArticleList();
        return Result.ok(Status.SUCCESS, articleList);
    }

    @GetMapping("/info")
    public Result<UserArticleDTO> getArticleInfo(@RequestParam("articleId") @JsonSerialize(using = ToStringSerializer.class) Long articleId){
        UserArticleDTO userArticleDTO = articleService.getInfo(articleId);
        return Result.ok(Status.SUCCESS, userArticleDTO);
    }

    @GetMapping("/recommend/list")
    public Result<List<UserArticleDTO>> getArticleRecommend() {
        List<UserArticleDTO> recommendList = articleService.getRecommendList();
        return Result.ok(Status.SUCCESS, recommendList);
    }

    @GetMapping("/review/list")
    public Result<List<ArticleReviewDTO>> getArticleReviewList(@RequestParam("articleId") Long articleId) {
        List<ArticleReviewDTO> articleReviewList = articleService.getArticleReviewList(articleId);
        return Result.ok(Status.SUCCESS, articleReviewList);
    }

    @PostMapping("/review/publish")
    public Result<String> publishArticleReview(@RequestBody ArticleReviewDTO articleReviewDTO) {
        articleService.publishArticleReview(articleReviewDTO);
        return Result.ok(Status.ARTICLEREVIEPUBLISHSUCCESS);
    }

}
