package com.yanmeng.controller.system;

import com.mybatisflex.core.paginate.Page;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.entity.TRole;
import com.yanmeng.framework.service.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/system/role")
@Slf4j
@RequiredArgsConstructor
public class SysRoleController {
    private final RoleService roleService;

    @GetMapping("/page")
    public Result<Page<TRole>> getRolePage(@RequestParam("pageNum") Integer pageNum, @RequestParam("pageSize") Integer pageSize){
        Page<TRole> rolePage =  roleService.getRoleListPage(pageNum, pageSize);
        return Result.ok(Status.SUCCESS);
    }

}
