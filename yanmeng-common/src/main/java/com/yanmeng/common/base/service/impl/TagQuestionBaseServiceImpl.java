package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TTagQuestion;
import com.yanmeng.common.mapper.TagQuestionMapper;
import com.yanmeng.common.base.service.TagQuestionBaseService;
import org.springframework.stereotype.Service;

/**
 * 标签题目表 服务层实现。
 *
 * @author admin
 * @since 2024-04-26
 */
@Service
public class TagQuestionBaseServiceImpl extends ServiceImpl<TagQuestionMapper, TTagQuestion> implements TagQuestionBaseService {

}
