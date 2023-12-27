package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.generator.entity.bo.UserBO;
import com.yanmeng.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * DATETIME: 2023/12/1 20:35
 * USER: admin
 **/
@RequestMapping("/user")
@RestController
@Tag(name = "用户接口")
public class UserController {
    private final UserService userService;
    private final HttpServletRequest request;
    @GetMapping("/info")
    public Result<UserBO> getUserInfo(){
        Long userId = (Long) request.getAttribute("userId");
        UserBO userInfo = userService.getUserInfo(userId);
        return Result.ok(Status.USERINFOSEARCHSUCCESS.getMsg(), userInfo);
    }

    @Autowired
    public UserController(UserService userService, HttpServletRequest request) {
        this.userService = userService;
        this.request = request;
    }
}
