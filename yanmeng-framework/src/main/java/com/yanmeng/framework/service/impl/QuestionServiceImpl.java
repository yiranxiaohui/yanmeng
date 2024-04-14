package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.QuestionBaseService;
import com.yanmeng.common.base.service.QuestionOptionBaseService;
import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.utils.ObjectUtils;
import com.yanmeng.framework.service.QuestionService;
import com.yanmeng.common.domain.entity.TQuestion;
import com.yanmeng.common.domain.entity.TQuestionOption;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionServiceImpl implements QuestionService {

    private final QuestionBaseService questionBaseService;

    private final QuestionOptionBaseService questionOptionBaseService;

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
}
