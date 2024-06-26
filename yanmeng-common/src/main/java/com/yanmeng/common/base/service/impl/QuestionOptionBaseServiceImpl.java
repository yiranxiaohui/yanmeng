package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TQuestionOption;
import com.yanmeng.common.base.mapper.QuestionOptionBaseMapper;
import com.yanmeng.common.base.service.QuestionOptionBaseService;
import org.springframework.stereotype.Service;

/**
 * 题目选项表 服务层实现。
 *
 * @author admin
 * @since 2024-06-26
 */
@Service
public class QuestionOptionBaseServiceImpl extends ServiceImpl<QuestionOptionBaseMapper, TQuestionOption> implements QuestionOptionBaseService {

}
