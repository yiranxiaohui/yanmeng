package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.CommunityDTO;
import com.yanmeng.framework.domain.dto.CommunityArticleDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
import com.yanmeng.framework.service.CommunityService;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.common.domain.entity.TCommunity;
import com.yanmeng.common.domain.entity.TLabel;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * DATETIME: 2024/1/31 15:12
 * USER: admin
 **/
@RestController
@RequestMapping("/community")
@RequiredArgsConstructor
@Tag(name = "社区接口", description = "社区")
public class CommunityController {

    private final HttpServletRequest request;
    private final CommunityService communityService;

    @GetMapping("/list")
//    @Operation(tags = "获取社区列表")
    public Result<List<CommunityDTO>> getCommunityList(){
        Long userId = (Long) request.getAttribute("userId");
        List<CommunityDTO> list = communityService.getCommunityByUserId(userId);
        return Result.ok(Status.SUCCESS, list);
    }

    @PostMapping("/add")
    public Result<String> addCommunity(@RequestBody CommunityDTO communityDTO){
        communityService.saveCommunity(communityDTO);
        return Result.ok();
    }

    @GetMapping("/info")
    public Result<CommunityDTO> getCommunityInfo(@RequestParam("communityId") Long communityId){
        CommunityDTO community = communityService.getCommunityInfoById(communityId);
        return Result.ok(Status.SUCCESS, community);
    }

    @GetMapping("/label/list")
    public Result<List<TLabel>> getLabelList(@RequestParam("communityId") Long communityId){
        List<TLabel> labelList = communityService.getLabelListById(communityId);
        return Result.ok(Status.SUCCESS, labelList);
    }

    @GetMapping("/article/list")
    public Result<List<UserArticleDTO>> getArticleList(@RequestParam("labelId") Long labelId){
//        System.out.println("labelId = " + labelId);
        List<UserArticleDTO> articleList = communityService.getArticleListByLabelId(labelId);
        return Result.ok(Status.SUCCESS, articleList);
    }

    @GetMapping("/article/info")
    public Result<TArticle> getArticleInfo(@RequestParam("articleId") Long articleId){
        TArticle tArticle =  communityService.getArticleById(articleId);
        return Result.ok(Status.SUCCESS, tArticle);
    }

    @PostMapping("/article/edit")
    public Result<String> articleEdit(@RequestBody CommunityArticleDTO communityArticleDTO){
        Long userId = (Long) request.getAttribute("userId");
        communityArticleDTO.getArticle().setAuthor(userId);
        boolean t  = communityService.articleEdit(communityArticleDTO.getCommunity(), communityArticleDTO.getArticle());
        if(t){
            return Result.ok(Status.ARTICLEEDITSUCCESS);
        }else {
            return Result.fail(Status.ARTICLEEDITERROR);
        }
    }
}
