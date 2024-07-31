package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserSession;
import com.yanmeng.common.base.mapper.UserSessionBaseMapper;
import com.yanmeng.common.base.service.UserSessionBaseService;
import org.springframework.stereotype.Service;

/**
 * 聊天会话表 服务层实现。
 *
 * @author admin
 * @since 2024-07-31
 */
@Service
public class UserSessionBaseServiceImpl extends ServiceImpl<UserSessionBaseMapper, TUserSession> implements UserSessionBaseService {

}
