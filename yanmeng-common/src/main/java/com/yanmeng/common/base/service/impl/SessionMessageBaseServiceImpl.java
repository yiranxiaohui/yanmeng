package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TSessionMessage;
import com.yanmeng.common.base.mapper.SessionMessageBaseMapper;
import com.yanmeng.common.base.service.SessionMessageBaseService;
import org.springframework.stereotype.Service;

/**
 * 会话消息表 服务层实现。
 *
 * @author admin
 * @since 2024-08-12
 */
@Service
public class SessionMessageBaseServiceImpl extends ServiceImpl<SessionMessageBaseMapper, TSessionMessage> implements SessionMessageBaseService {

}
