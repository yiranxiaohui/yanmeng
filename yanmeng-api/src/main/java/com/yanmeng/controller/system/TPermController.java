package com.yanmeng.controller.system;


import cn.hutool.core.bean.BeanUtil;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.AddPermRequest;
import com.yanmeng.common.domain.entity.TPerm;
import com.yanmeng.framework.service.PermService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 角色表 前端控制器
 * </p>
 *
 * @author OpenX
 * @since 2024-08-21
 */
@RestController
@RequestMapping("/system/perm")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "权限管理")
public class TPermController {

    private final PermService permService;

    @GetMapping("/list")
    public Result<List<TPerm>> getPermAll(){
        List<TPerm> perms = permService.list();
        return Result.ok(Status.SUCCESS, perms);
    }

    @PostMapping("/add")
    public Result<TPerm> addPerm(@RequestBody AddPermRequest addPermRequest){
        permService.add(addPermRequest);
        return Result.ok("添加成功");
    }

    @DeleteMapping("/delete")
    public Result<String> deletePerm(@RequestParam("permId") Integer permId){
        boolean b = permService.deleteById(permId);
        return b ? Result.ok("删除成功") : Result.fail("删除失败");
    }

    @GetMapping("/get")
    public Result<TPerm> getPerm(@RequestParam("permId") Integer permId){
        TPerm tPerm = permService.getById(permId);
        return Result.ok(Status.SUCCESS, tPerm);
    }

    @PutMapping("/update")
    public Result<String> updatePerm(@RequestBody TPerm tPerm){
        boolean b = permService.update(tPerm);
        return b ? Result.ok("更新成功") : Result.fail("更新失败");
    }
}
