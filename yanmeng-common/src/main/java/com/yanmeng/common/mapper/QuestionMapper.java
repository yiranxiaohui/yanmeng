package com.yanmeng.common.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yanmeng.common.domain.dto.QuestionErrorDTO;
import com.yanmeng.common.domain.entity.TQuestion;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;

/**
 * 题目表 映射层。
 *
 * @author admin
 * @since 2024-04-22
 */

public interface QuestionMapper extends BaseMapper<TQuestion> {

    QuestionErrorDTO getQuestionError(@Param("questionId") Long questionId, @Param("optionId") Long optionId, @Param("userId") Long userId);

    @Insert("insert into t_user_question_error_summary (user_id,question_type,question_summary) values (#{userId},#{questionType},#{questionSummary})")
    String reviewError(Long userId, String questionType, String questionSummary);
}