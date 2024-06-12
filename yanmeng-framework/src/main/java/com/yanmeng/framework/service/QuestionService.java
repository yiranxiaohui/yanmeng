package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.domain.dto.QuestionErrorDTO;
import com.yanmeng.common.domain.entity.TTag;
import com.yanmeng.common.domain.entity.TUserQuestionError;

import java.util.List;

public interface QuestionService {
    List<Question> getQuestionList();

    List<Question> getQuestionListByTagId(Long tagId);

    List<TTag> getTagList();

    List<Question> getQuestionListBySubjectId(Long subjectId);

    String addError(TUserQuestionError error);

    String reviewError();

    List<QuestionErrorDTO> getErrorList();
}
