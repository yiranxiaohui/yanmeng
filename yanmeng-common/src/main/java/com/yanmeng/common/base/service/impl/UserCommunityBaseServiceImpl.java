package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserCommunity;
import com.yanmeng.common.base.mapper.UserCommunityBaseMapper;
import com.yanmeng.common.base.service.UserCommunityBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户社区表 服务层实现。
 *
 * @author admin
 * @since 2024-07-29
 */
@Service
public class UserCommunityBaseServiceImpl extends ServiceImpl<UserCommunityBaseMapper, TUserCommunity> implements UserCommunityBaseService {

}
