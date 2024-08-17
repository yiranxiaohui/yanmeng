package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserQuestionError;
import com.yanmeng.common.base.mapper.UserQuestionErrorBaseMapper;
import com.yanmeng.common.base.service.UserQuestionErrorBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户错题本 服务层实现。
 *
 * @author admin
 * @since 2024-08-17
 */
@Service
public class UserQuestionErrorBaseServiceImpl extends ServiceImpl<UserQuestionErrorBaseMapper, TUserQuestionError> implements UserQuestionErrorBaseService {

}
