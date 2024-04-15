package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.School;
import com.yanmeng.common.domain.entity.TSchool;
import com.yanmeng.framework.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/school")
@RequiredArgsConstructor
public class SchoolController {
    private final SchoolService schoolService;

    @GetMapping("/search")
    public Result<List<School>> getSchoolNameByKeyword(@RequestParam("keyword") String keyword){
        List<School> schoolList = schoolService.getSchoolNameByKeyword(keyword);
        return Result.ok(Status.SUCCESS, schoolList);
    }

    @GetMapping("/list")
    public Result<List<School>> getSchoolList(){
        List<School> schoolList = schoolService.getSchoolList();
        return Result.ok(Status.SUCCESS, schoolList);
    }

}
