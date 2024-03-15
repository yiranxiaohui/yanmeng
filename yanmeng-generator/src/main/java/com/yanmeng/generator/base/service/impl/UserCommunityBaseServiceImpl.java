package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TUserCommunity;
import com.yanmeng.generator.mapper.UserCommunityMapper;
import com.yanmeng.generator.base.service.UserCommunityBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户社区表 服务层实现。
 *
 * @author admin
 * @since 2024-03-06
 */
@Service
public class UserCommunityBaseServiceImpl extends ServiceImpl<UserCommunityMapper, TUserCommunity> implements UserCommunityBaseService {

}
