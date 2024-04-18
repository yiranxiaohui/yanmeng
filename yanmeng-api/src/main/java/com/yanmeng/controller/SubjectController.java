package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.Subject;
import com.yanmeng.common.domain.entity.TSubject;
import com.yanmeng.framework.service.SubjectService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/subject")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "题单模块")
public class SubjectController {
    private final SubjectService subjectService;

    @GetMapping("/list")
    public Result<List<Subject>> getSubjectList(){
        List<Subject> subjectList = subjectService.getSubjectList();
        return Result.ok(Status.SUCCESS, subjectList);
    }

    @GetMapping("")
    public Result<List<Subject>> getSubject(@RequestParam("subjectId") Long subjectId){
        List<Subject> subjectList = subjectService.getSubjectBySubjectId(subjectId);
        return Result.ok(Status.SUCCESS, subjectList);
    }

}
