package com.yanmeng.controller.system;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.Menu;
import com.yanmeng.common.domain.dto.Route;
import com.yanmeng.framework.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/system/menu")
@RequiredArgsConstructor
@Tag(name = "系统菜单")
public class MenuController {
    private final MenuService menuService;

    @GetMapping("/list")
    @Operation(summary = "获取菜单列表")
    public Result<List<Menu>> getMenuList(@RequestParam(value = "keywords", required = false) String keywords){
        List<Menu> menuList = menuService.getMenuList();
        return Result.ok(Status.SUCCESS, menuList);
    }

    @GetMapping("/route/list")
    @Operation(summary = "获取菜单路由列表")
    public Result<List<Route>> getMenuRouteList(){
        List<Route> routeList = menuService.getMenuRouteList();
        return Result.ok(Status.SUCCESS, routeList);
    }

    @GetMapping("/options")
    public Result<List<String>> getMenuOptions(){
//        menuService
        return null;
    }
}
