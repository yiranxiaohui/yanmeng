package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TChatSession;
import com.yanmeng.common.base.mapper.ChatSessionBaseMapper;
import com.yanmeng.common.base.service.ChatSessionBaseService;
import org.springframework.stereotype.Service;

/**
 * 聊天会话表 服务层实现。
 *
 * @author admin
 * @since 2024-08-22
 */
@Service
public class ChatSessionBaseServiceImpl extends ServiceImpl<ChatSessionBaseMapper, TChatSession> implements ChatSessionBaseService {

}
