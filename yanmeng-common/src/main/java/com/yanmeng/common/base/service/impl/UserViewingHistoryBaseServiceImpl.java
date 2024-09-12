package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserViewingHistory;
import com.yanmeng.common.base.mapper.UserViewingHistoryBaseMapper;
import com.yanmeng.common.base.service.UserViewingHistoryBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户观看记录表 服务层实现。
 *
 * @author admin
 * @since 2024-09-11
 */
@Service
public class UserViewingHistoryBaseServiceImpl extends ServiceImpl<UserViewingHistoryBaseMapper, TUserViewingHistory> implements UserViewingHistoryBaseService {

}
