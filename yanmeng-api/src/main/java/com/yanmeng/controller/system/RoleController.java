package com.yanmeng.controller.system;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.RoleOption;
import com.yanmeng.framework.service.RoleService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("/system/role")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "角色管理")
public class RoleController {

    private final RoleService roleService;

    @GetMapping("/options")
    public Result<List<RoleOption>> getRoleOptions(){
        List<RoleOption> roleOptions = roleService.getRoleOptions();
        return Result.ok(Status.SUCCESS, roleOptions);
    }

}
