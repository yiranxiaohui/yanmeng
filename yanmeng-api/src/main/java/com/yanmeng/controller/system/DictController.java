package com.yanmeng.controller.system;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/system/dict")
public class DictController {

    @GetMapping("/options")
    public void getDictOptions(){

    }
}
