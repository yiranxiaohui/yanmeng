package com.yanmeng.common.base.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.base.service.QuestionBaseService;
import com.yanmeng.common.base.service.QuestionOptionBaseService;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.QuestionErrorDTO;
import com.yanmeng.common.domain.entity.TQuestion;
// Highlighted class: TQuestionOption
import com.yanmeng.common.domain.entity.TQuestionOption;
import com.yanmeng.common.domain.entity.TUserQuestionError;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.mapper.UserQuestionErrorMapper;
import com.yanmeng.common.base.service.UserQuestionErrorBaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.yanmeng.common.domain.Status.SELECTERROR;

/**
 * 用户错题本 服务层实现。
 *
 * @author admin
 * @since 2024-04-26
 */
@Service
public class UserQuestionErrorBaseServiceImpl extends ServiceImpl<UserQuestionErrorMapper, TUserQuestionError> implements UserQuestionErrorBaseService {

    @Autowired
    private QuestionBaseService questionBaseService;
    @Autowired
    private QuestionOptionBaseService questionOptionBaseService;

    public QuestionErrorDTO getQuestionError(Long questionId, Long wrongOptionId, Long correctOptionId) {
        TQuestion tQuestion = questionBaseService.getById(questionId);
        TQuestionOption wrongOption = questionOptionBaseService.getById(wrongOptionId);

        // 从题目选项表中获取所有选项，并筛选出正确的选项
        List<TQuestionOption> options = questionOptionBaseService.list(
                new QueryWrapper()
                        .eq("question_id", questionId)
                        .eq("is_correct", 1)
        );
        TQuestionOption correctOption = options.isEmpty() ? null : options.get(0);

        if (tQuestion != null && wrongOption != null && correctOption != null) {
            return new QuestionErrorDTO(
                    tQuestion.toString(),
                    wrongOption.toString(),
                    correctOption.toString()
            );
        }

        throw new GlobalException(Status.SELECTERROR);
    }
}
