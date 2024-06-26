package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TSubjectQuestion;
import com.yanmeng.common.base.mapper.SubjectQuestionBaseMapper;
import com.yanmeng.common.base.service.SubjectQuestionBaseService;
import org.springframework.stereotype.Service;

/**
 * 题单问题表 服务层实现。
 *
 * @author admin
 * @since 2024-06-26
 */
@Service
public class SubjectQuestionBaseServiceImpl extends ServiceImpl<SubjectQuestionBaseMapper, TSubjectQuestion> implements SubjectQuestionBaseService {

}
