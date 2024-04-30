package com.yanmeng.controller.system;

import com.mybatisflex.core.paginate.Page;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.User;
import com.yanmeng.framework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/system/user")
@RequiredArgsConstructor
public class SysUserController {
    private final UserService userService;

    @DeleteMapping("/delete/{userId}")
    public Result<String> deleteUser(@PathVariable("userId") Long userId){
//        System.out.println("userId = " + userId);
        userService.deleteUserByUserId(userId);
        return Result.ok(Status.DELETESUCCESS);
    }

    @GetMapping("/page")
    public Result<Page<User>> getUserPageList(@RequestParam("pageNum") Integer pageNum, @RequestParam("pageSize") Integer pageSize){
        Page<User> userPageList = userService.getUserListOfPage(pageNum, pageSize);
        return Result.ok(Status.SUCCESS, userPageList);
    }

    @GetMapping("/{id}/form")
    public Result<User> getUserFormData(@PathVariable("id") Long id){
        User user = userService.getUserById(id);
        return Result.ok(Status.SUCCESS, user);
    }

    @PutMapping("/update")
    public Result<User> updateUser(@RequestBody User user){
        userService.updateUser(user);
        return Result.ok(Status.UPDATESUCCESS);
    }

}
