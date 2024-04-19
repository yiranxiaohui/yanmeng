package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.domain.entity.*;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.ObjectUtils;
import com.yanmeng.framework.service.QuestionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionServiceImpl implements QuestionService {
    private final HttpServletRequest request;
    private final QuestionBaseService questionBaseService;
    private final QuestionOptionBaseService questionOptionBaseService;
    private final TagQuestionBaseService tagQuestionBaseService;
    private final TagBaseService tagBaseService;
    private final SubjectQuestionBaseService subjectQuestionBaseService;
    private final UserQuestionErrorBaseService userQuestionErrorBaseService;

    @Override
    public List<Question> getQuestionList() {
        List<Question> questionList = new ArrayList<>();
        List<TQuestion> tQuestionList = questionBaseService.list();
        tQuestionList.forEach(i -> {
            List<TQuestionOption> tQuestionOptionList = questionOptionBaseService.list(new QueryWrapper().eq("question_id", i.getId()));
            questionList.add(ObjectUtils.toQuestion(i, tQuestionOptionList));
        });
        return questionList;
    }

    @Override
    public List<Question> getQuestionListByTagId(Long tagId) {
        List<Question> questionList = new ArrayList<>();
        List<TTagQuestion> list = tagQuestionBaseService.list(new QueryWrapper().eq("tag_id", tagId));
        List<Long> questionIdList = list.stream().map(TTagQuestion::getQuestionId).collect(Collectors.toList());
        List<TQuestion> tQuestionList = questionBaseService.listByIds(questionIdList);
        tQuestionList.forEach(i -> {
            List<TQuestionOption> tQuestionOptionList = questionOptionBaseService.list(new QueryWrapper().eq("question_id", i.getId()));
            questionList.add(ObjectUtils.toQuestion(i, tQuestionOptionList));
        });
        return questionList;
    }

    @Override
    public List<TTag> getTagList() {
        List<TTagQuestion> list = tagQuestionBaseService.list();
        if(!CollectionUtils.isEmpty(list)){
            Set<Long> tagSet = list.stream().map(TTagQuestion::getTagId).collect(Collectors.toSet());
            List<TTag> tTags = tagBaseService.listByIds(tagSet);
            return tTags;
        }
        return null;
    }

    @Override
    public List<Question> getQuestionListBySubjectId(Long subjectId) {
        List<Question> questionList = new ArrayList<>();
        List<TSubjectQuestion> list = subjectQuestionBaseService.list(new QueryWrapper().eq("subject_id", subjectId));
        List<Long> questionIdList = list.stream().map(TSubjectQuestion::getQuestionId).collect(Collectors.toList());
        if(CollectionUtils.isEmpty(questionIdList)) throw new GlobalException(Status.SUBJECTNOTFOUND);
        List<TQuestion> tQuestionList = questionBaseService.listByIds(questionIdList);
        tQuestionList.forEach(i -> {
            List<TQuestionOption> tQuestionOptionList = questionOptionBaseService.list(new QueryWrapper().eq("question_id", i.getId()));
            questionList.add(ObjectUtils.toQuestion(i, tQuestionOptionList));
        });
        return questionList;
    }

    @Override
    public void addError(TUserQuestionError error) {
        Long userId = (Long) request.getAttribute("userId");
        error.setUserId(userId);
        error.setTime(LocalDateTime.now());
        boolean save = userQuestionErrorBaseService.save(error);
        if(!save) throw new GlobalException(Status.SAVEERROR);
    }
}
