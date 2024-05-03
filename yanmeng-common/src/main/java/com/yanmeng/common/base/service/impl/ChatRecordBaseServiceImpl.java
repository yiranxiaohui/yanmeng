package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TChatRecord;
import com.yanmeng.common.base.service.ChatRecordBaseService;
import com.yanmeng.common.mapper.TChatRecordMapper;
import org.springframework.stereotype.Service;

/**
 *  服务层实现。
 *
 * @author admin
 * @since 2024-04-30
 */
@Service
public class ChatRecordBaseServiceImpl extends ServiceImpl<TChatRecordMapper, TChatRecord> implements ChatRecordBaseService {

}
