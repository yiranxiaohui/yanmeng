package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.framework.service.CourseService;
import com.yanmeng.common.domain.entity.TCourse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/course")
@RequiredArgsConstructor
@Tag(name = "课程接口")
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/list")
    public Result<List<TCourse>> getCourseList() {
        List<TCourse> courseList =  courseService.getCourseList();
        return Result.ok(Status.SUCCESS, courseList);
    }

    @GetMapping("/recommend")
    public Result<List<TCourse>> getRecommendCourse() {
        List<TCourse> recommend = courseService.getRecommend();
        return Result.ok(Status.SUCCESS, recommend);
    }

}
