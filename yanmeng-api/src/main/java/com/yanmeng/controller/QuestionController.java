package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.domain.entity.TTag;
import com.yanmeng.framework.service.QuestionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/question")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "题目模块")
public class QuestionController {
    private final QuestionService questionService;

    @GetMapping("/list")
    public Result<List<Question>> getQuestionList(){
        List<Question> questionList = questionService.getQuestionList();
        return Result.ok(Status.SUCCESS, questionList);
    }

    @GetMapping("/tag/list")
    public Result<List<TTag>> getTagList(){
        List<TTag> tagList = questionService.getTagList();
        return Result.ok(Status.SUCCESS, tagList);
    }


}
