package com.yanmeng.common.base.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.base.service.QuestionOptionBaseService;
import com.yanmeng.common.domain.dto.QuestionErrorDTO;
import com.yanmeng.common.domain.entity.TQuestion;
import com.yanmeng.common.domain.entity.TQuestionOption;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.mapper.QuestionMapper;
import com.yanmeng.common.base.service.QuestionBaseService;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 题目表 服务层实现。
 *
 * @author admin
 * @since 2024-04-26
 */
@Service
public class QuestionBaseServiceImpl extends ServiceImpl<QuestionMapper, TQuestion> implements QuestionBaseService {

}
