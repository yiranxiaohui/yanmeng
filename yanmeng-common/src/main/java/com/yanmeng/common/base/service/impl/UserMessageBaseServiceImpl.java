package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserMessage;
import com.yanmeng.common.base.mapper.UserMessageBaseMapper;
import com.yanmeng.common.base.service.UserMessageBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户消息表 服务层实现。
 *
 * @author admin
 * @since 2024-07-29
 */
@Service
public class UserMessageBaseServiceImpl extends ServiceImpl<UserMessageBaseMapper, TUserMessage> implements UserMessageBaseService {

}
