package com.yanmeng.controller.system;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.framework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController("/system/user")
@RequiredArgsConstructor
public class SysUserController {
    private final UserService userService;

    @DeleteMapping("/delete/{userId}")
    public Result<String> deleteUser(@PathVariable Long userId){
        userService.deleteUserByUserId(userId);
        return Result.ok(Status.DELETESUCCESS);
    }

}
