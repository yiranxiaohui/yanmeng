package com.yanmeng.common.base.service;

import com.mybatisflex.core.service.IService;
import com.yanmeng.common.domain.dto.QuestionErrorDTO;
import com.yanmeng.common.domain.entity.TQuestion;
import org.apache.ibatis.annotations.Select;

/**
 * 题目表 服务层。
 *
 * @author admin
 * @since 2024-04-26
 */
public interface QuestionBaseService extends IService<TQuestion> {
}
