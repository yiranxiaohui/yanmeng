package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.QuestionBaseService;
import com.yanmeng.common.base.service.QuestionOptionBaseService;
import com.yanmeng.common.base.service.TagBaseService;
import com.yanmeng.common.base.service.TagQuestionBaseService;
import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.domain.entity.TTag;
import com.yanmeng.common.domain.entity.TTagQuestion;
import com.yanmeng.common.utils.ObjectUtils;
import com.yanmeng.framework.service.QuestionService;
import com.yanmeng.common.domain.entity.TQuestion;
import com.yanmeng.common.domain.entity.TQuestionOption;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionServiceImpl implements QuestionService {
    private final QuestionBaseService questionBaseService;
    private final QuestionOptionBaseService questionOptionBaseService;
    private final TagQuestionBaseService tagQuestionBaseService;
    private final TagBaseService tagBaseService;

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
}
