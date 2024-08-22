package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.AddCourseRequest;
import com.yanmeng.common.domain.dto.AddPermRequest;
import com.yanmeng.common.domain.dto.UpdateCourseRequest;
import com.yanmeng.common.domain.entity.TPerm;
import com.yanmeng.framework.service.CourseService;
import com.yanmeng.common.domain.entity.TCourse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/get")
    public Result<TCourse> getCourseById(@RequestParam("courseId") Long courseId) {
        TCourse course = courseService.getCourseById(courseId);
        return Result.ok(Status.SUCCESS, course);
    }

    @PostMapping("/add")
    public Result<TPerm> addPerm(@RequestBody AddCourseRequest addCourseRequest){
        courseService.add(addCourseRequest);
        return Result.ok("添加成功");
    }

    @DeleteMapping("/delete")
    public Result<String> deletePerm(@RequestParam("courseId") Long courseId){
        boolean b = courseService.deleteById(courseId);
        return b ? Result.ok("删除成功") : Result.fail("删除失败");
    }

    @PutMapping("/update")
    public Result<String> updatePerm(@RequestBody UpdateCourseRequest updateCourseRequest){
        boolean b = courseService.update(updateCourseRequest);
        return b ? Result.ok("更新成功") : Result.fail("更新失败");
    }

}
