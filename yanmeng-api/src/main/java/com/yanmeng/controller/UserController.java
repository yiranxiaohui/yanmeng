package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.*;
import com.yanmeng.framework.service.UserService;
import com.yanmeng.common.domain.entity.TUser;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Update;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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
    public Result<UserInfo> getUserInfo(){
        Long userId = (Long) request.getAttribute("userId");
        UserInfo userInfo = userService.getUserInfo(userId);
        return Result.ok(Status.USERINFOSEARCHSUCCESS.getMsg(), userInfo);
    }

    @GetMapping("/vo")
    public Result<UserVO> getUserVO() {
        return Result.ok(Status.SUCCESS, userService.getUserVO());
    }

    @GetMapping("/info/id")
    public Result<UserInfo> getUserInfoById(@RequestParam("userId") Long userId){
        UserInfo userInfo = userService.getUserInfo(userId);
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

    @PatchMapping("/password")
    public Result<String> updateUserPassword(@RequestParam("userId") Long userId, @RequestParam("password") String password){
        userService.updateUserPasswordByUserId(TUser.builder().id(userId).password(password).build());
        return Result.ok(Status.UPDATESUCCESS);
    }

    @PutMapping("/school")
    public Result<String> updateUserSchool(@RequestBody Map<String, Long> map){
        Long userId = (Long) request.getAttribute("userId");
        Long schoolId = map.get("schoolId");
        userService.updateUserSchoolByUserId(userId, schoolId);
        return Result.ok(Status.UPDATESUCCESS);
    }

    @PutMapping("/sex")
    public Result<String> updateUserSex(@RequestBody UserInfo userInfo){
        Long userId = (Long) request.getAttribute("userId");
        userInfo.setUserId(userId);
        userService.updateUserSexByUserId(userInfo);
        return Result.ok(Status.UPDATESUCCESS);
    }

    @PutMapping("/nickname")
    public Result<String> updateUserNickname(@RequestBody UserInfo userInfo){
        Long userId = (Long) request.getAttribute("userId");
        userInfo.setUserId(userId);
        userService.updateUserNickNameByUserId(userInfo);
        return Result.ok(Status.UPDATESUCCESS);
    }

    @PutMapping("/phone")
    public Result<String> updateUserPhone(@RequestBody UserInfo userInfo){
        Long userId = (Long) request.getAttribute("userId");
        userInfo.setUserId(userId);
        userService.updateUserPhoneByUserId(userInfo);
        return Result.ok(Status.UPDATESUCCESS);
    }

    @PostMapping("/follow/{followee}")
    public Result<String> followUser(@PathVariable("followee") Long followee) {
        userService.followUser(followee);
        return Result.ok(Status.USERFOLLOWESUCCESS);
    }

    @GetMapping("/search")
    public Result<List<UserDTO>> searchUser(@RequestParam("keyword") String keyword){
        List<UserDTO> userDTOList = userService.searchUser(keyword);
        return Result.ok(Status.SUCCESS, userDTOList);
    }

    @PostMapping("/add")
    public Result<TUser> addUser(@RequestBody UserAddRequest userAddRequest){
        TUser tUser = userService.addUser(userAddRequest);
        return Result.ok(Status.REGISTERSUCCESS, tUser);
    }

    @PutMapping("/updateRole")
    public Result<String> updateRole(@RequestParam("userId") Long userId, @RequestParam("role") String role) {
        Status status = userService.updateRole(userId, role);
        if (status.getCode() == 200) {
            return Result.ok(status.getMsg());
        } else {
            return Result.fail(status.getMsg());
        }
    }
}
