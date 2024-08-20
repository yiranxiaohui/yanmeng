package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TQuestion;
import com.yanmeng.common.base.mapper.QuestionBaseMapper;
import com.yanmeng.common.base.service.QuestionBaseService;
import org.springframework.stereotype.Service;

/**
 * 题目表 服务层实现。
 *
 * @author admin
 * @since 2024-08-19
 */
@Service
public class QuestionBaseServiceImpl extends ServiceImpl<QuestionBaseMapper, TQuestion> implements QuestionBaseService {

}
