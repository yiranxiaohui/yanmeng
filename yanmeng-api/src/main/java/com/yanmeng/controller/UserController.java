package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.PageList;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.framework.service.UserService;
import com.yanmeng.generator.domain.entity.TUser;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * DATETIME: 2023/12/1 20:35
 * USER: admin
 **/
@RequestMapping("/user")
@RestController
@Tag(name = "用户接口")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final HttpServletRequest request;
    @GetMapping("/info")
    public Result<TUser> getUserInfo(){
        Long userId = (Long) request.getAttribute("userId");
        TUser userInfo = userService.getUserInfo(userId);
        return Result.ok(Status.USERINFOSEARCHSUCCESS.getMsg(), userInfo);
    }

    @GetMapping("/list")
    public Result<List<UserDTO>> getUserList() {
        List<UserDTO> userDTOList =  userService.getUserList();
        return Result.ok(Status.SUCCESS, userDTOList);
    }

    @PutMapping("/update")
    public Result<String> updateUserInfo(@RequestBody UserDTO userDTO) {
        userService.updateUserInfoByUserDTO(userDTO);
        return Result.ok(Status.UPDATESUCCESS);
    }

    @GetMapping("/page")
    public Result<PageList<TUser>> getUserPageList(@RequestParam("pageNum") Integer pageNum, @RequestParam("pageSize") Integer pageSize){
        PageList<TUser> userPageList;
        userPageList = userService.getUserListOfPage(pageNum, pageSize);
        return Result.ok(Status.SUCCESS, userPageList);
    }

    @PatchMapping("/password")
    public Result<String> updateUserPassword(@RequestParam("userId") Long userId, @RequestParam("password") String password){
        userService.updateUserPasswordByUserId(TUser.builder().id(userId).password(password).build());
        return Result.ok(Status.UPDATESUCCESS);
    }
}
