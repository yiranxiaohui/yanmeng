package com.yiran.yanmeng.controller;

import com.yiran.yanmeng.entity.TUser;
import com.yiran.yanmeng.exception.UserNotFoundException;
import com.yiran.yanmeng.response.Result;
//import com.yiran.yanmeng.response.Status;
import com.yiran.yanmeng.response.Status;
import com.yiran.yanmeng.service.TUserService;
import com.yiran.yanmeng.service.UserService;
import com.yiran.yanmeng.service.impl.TUserServiceImpl;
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
public class UserController {
    private final TUserService tUserService;
    private final UserService userService;

    @GetMapping("/info")
    public Result<TUser> getUserInfo(HttpServletRequest request){
        Long userId = (Long) request.getAttribute("userId");
        TUser user = tUserService.getById(userId);
        if(null == user) throw new UserNotFoundException();
        userService.setUserAavtar(user);
        return Result.ok(Status.USERINFOSEARCHSUCCESS.getMsg(), user);
    }

    @Autowired
    public UserController(TUserService tUserService, UserService userService) {
        this.tUserService = tUserService;
        this.userService = userService;
    }
}
