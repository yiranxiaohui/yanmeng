package com.yanmeng.common.base.service;

import com.mybatisflex.core.service.IService;
import com.yanmeng.common.domain.dto.QuestionErrorDTO;
import com.yanmeng.common.domain.entity.TUserQuestionError;

/**
 * 用户错题本 服务层。
 *
 * @author admin
 * @since 2024-04-26
 */
public interface UserQuestionErrorBaseService extends IService<TUserQuestionError> {
    public QuestionErrorDTO getQuestionError(Long questionId, Long wrongOptionId, Long correctOptionId);
}
