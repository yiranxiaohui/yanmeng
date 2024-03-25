package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class MenuController {
//    private final

    public Result<String> getMenuList(){

        return null;
    }
}
