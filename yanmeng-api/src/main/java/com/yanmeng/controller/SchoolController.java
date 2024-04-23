package com.yanmeng.controller;

import com.mybatisflex.core.paginate.Page;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.School;
import com.yanmeng.common.domain.entity.TSchool;
import com.yanmeng.framework.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.checkerframework.framework.qual.RequiresQualifier;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/page")
    public Result<Page<School>> getSchoolPage(@RequestParam("pageNumber") Integer pageNumber, @RequestParam("pageSize") Integer pageSize){
        Page<School> schoolPage = schoolService.getSchoolPage(pageNumber, pageSize);
        return Result.ok(Status.SUCCESS, schoolPage);
    }

    @GetMapping("/graduate/list")
    public Result<Page<School>> getGraduateSchoolList(@RequestParam("page") Integer page, @RequestParam("size") Integer size, @RequestParam("keyword") String keyword){
        Page<School> schoolPage = schoolService.getSchoolListForPage(page, size, keyword);
        return Result.ok(Status.SUCCESS, schoolPage);
    }

    @GetMapping("/info")
    public Result<School> getSchoolInfo(@RequestParam("id") Long id){
        School school = schoolService.getSchoolInfo(id);
        return Result.ok(Status.SUCCESS, school);
    }
}
