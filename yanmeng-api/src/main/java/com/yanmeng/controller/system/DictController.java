package com.yanmeng.controller.system;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.entity.TDict;
import com.yanmeng.framework.service.DictService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/system/dict")
@RequiredArgsConstructor
public class DictController {
    private final DictService dictService;

    @GetMapping("/{name}/options")
    public Result<List<TDict>> getDictOptions(@PathVariable("name") String name){
        List<TDict> dictList = dictService.getOptionsByName(name);
        return Result.ok(Status.SUCCESS, dictList);
    }
}
