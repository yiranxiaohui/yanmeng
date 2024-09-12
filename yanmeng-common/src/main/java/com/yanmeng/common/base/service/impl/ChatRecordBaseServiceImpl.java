package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TChatRecord;
import com.yanmeng.common.base.mapper.ChatRecordBaseMapper;
import com.yanmeng.common.base.service.ChatRecordBaseService;
import org.springframework.stereotype.Service;

/**
 * 对话记录 服务层实现。
 *
 * @author admin
 * @since 2024-09-11
 */
@Service
public class ChatRecordBaseServiceImpl extends ServiceImpl<ChatRecordBaseMapper, TChatRecord> implements ChatRecordBaseService {

}
