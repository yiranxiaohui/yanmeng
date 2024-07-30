package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TMessage;
import com.yanmeng.common.base.mapper.MessageBaseMapper;
import com.yanmeng.common.base.service.MessageBaseService;
import org.springframework.stereotype.Service;

/**
 * 消息表 服务层实现。
 *
 * @author admin
 * @since 2024-07-29
 */
@Service
public class MessageBaseServiceImpl extends ServiceImpl<MessageBaseMapper, TMessage> implements MessageBaseService {

}
