package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.entity.dto.CommunityDTO;
import com.yanmeng.generator.entity.bo.CommunityBO;
import com.yanmeng.service.CommunityService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
        List<CommunityDTO> list = communityService.getCommunityByUser(userId);
        return Result.ok(Status.SUCCESS.getMsg(), list);
    }

    @Autowired
    public CommunityController(HttpServletRequest request, CommunityService communityService) {
        this.request = request;
        this.communityService = communityService;
    }
}
