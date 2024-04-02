//package com.yanmeng.controller;
//
//import com.yanmeng.common.domain.Result;
//import com.yanmeng.common.domain.Status;
//import com.yanmeng.framework.domain.dto.MenuDTO;
//import com.yanmeng.framework.service.AdminService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/admin")
//@RequiredArgsConstructor
//public class AdminController {
//    private final AdminService adminService;
//
//    @GetMapping("/menu/list")
//    public Result<List<MenuDTO>> getMenuList(){
//        List<MenuDTO> menuList = adminService.getMenuList();
//        return Result.ok(Status.SUCCESS, menuList);
//    }
//}
