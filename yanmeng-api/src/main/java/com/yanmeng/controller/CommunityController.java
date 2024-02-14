package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.entity.dto.CommunityDTO;
import com.yanmeng.framework.domain.dto.ArticleDTO;
import com.yanmeng.framework.service.CommunityService;
import com.yanmeng.generator.domain.entity.TLabel;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * DATETIME: 2024/1/31 15:12
 * USER: admin
 **/
@RestController
@RequestMapping("/community")
public class CommunityController {

    private final HttpServletRequest request;
    private final CommunityService communityService;

    @GetMapping("/list")
    public Result<List<CommunityDTO>> getCommunityList(){
        Long userId = (Long) request.getAttribute("userId");
        List<CommunityDTO> list = communityService.getCommunityByUserId(userId);
        return Result.ok(Status.SUCCESS, list);
    }

    @GetMapping("/label/list")
    public Result<List<TLabel>> getLabelList(@RequestParam Long communityId){
        List<TLabel> labelList = communityService.getLabelListById(communityId);
        return Result.ok(Status.SUCCESS, labelList);
    }

    @GetMapping("/article/list")
    public Result<List<ArticleDTO>> getArticleList(@RequestParam Long labelId){
//        System.out.println("labelId = " + labelId);
        List<ArticleDTO> articleList = communityService.getArticleListByLabelId(labelId);
        return Result.ok(Status.SUCCESS, articleList);
    }


    @Autowired
    public CommunityController(HttpServletRequest request, CommunityService communityService) {
        this.request = request;
        this.communityService = communityService;
    }
}
