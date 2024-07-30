package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserFollow;
import com.yanmeng.common.base.mapper.UserFollowBaseMapper;
import com.yanmeng.common.base.service.UserFollowBaseService;
import org.springframework.stereotype.Service;

/**
 * 关注表 服务层实现。
 *
 * @author admin
 * @since 2024-07-30
 */
@Service
public class UserFollowBaseServiceImpl extends ServiceImpl<UserFollowBaseMapper, TUserFollow> implements UserFollowBaseService {

}
