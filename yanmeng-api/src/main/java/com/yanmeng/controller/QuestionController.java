package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.domain.entity.TTag;
import com.yanmeng.common.domain.entity.TUserQuestionError;
import com.yanmeng.framework.service.GPTService;
import com.yanmeng.framework.service.QuestionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "题目模块")
public class QuestionController {

    @Resource
    private GPTService gptService;
    @Resource
    private final QuestionService questionService;

//    @GetMapping("/list")
//    public Result<List<Question>> getQuestionList(@RequestParam("tagId") Long tagId){
//        List<Question> questionList = questionService.getQuestionListByTagId(tagId);
//        return Result.ok(Status.SUCCESS, questionList);
//    }

    @GetMapping("/list")
    public Result<List<Question>> getQuestionList(@RequestParam("subjectId") Long subjectId){
        List<Question> questionList = questionService.getQuestionListBySubjectId(subjectId);
        return Result.ok(Status.SUCCESS, questionList);
    }

//    @GetMapping("/{tagId}")
//    public Result<List<Question>> getQuestionList(@RequestParam("tagId") Long tagId){
//        List<Question> questionList = questionService.getQuestionListByTagId(tagId);
//        return Result.ok(Status.SUCCESS, questionList);
//    }

    @GetMapping("/tag/list")
    public Result<List<TTag>> getTagList(){
        List<TTag> tagList = questionService.getTagList();
        return Result.ok(Status.SUCCESS, tagList);
    }

    @PostMapping("/error/add")
    public Result<String> addError(@RequestBody TUserQuestionError error){
        questionService.addError(error);
        return Result.ok();
    }

    @PostMapping("/error/summary")
    public Result<String> ReviewError(){
        String s = questionService.reviewError();
        return Result.ok(s);
    }
}
