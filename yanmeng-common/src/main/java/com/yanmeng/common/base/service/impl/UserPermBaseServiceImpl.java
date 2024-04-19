package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserPerm;
import com.yanmeng.common.mapper.UserPermMapper;
import com.yanmeng.common.base.service.UserPermBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户权限表 服务层实现。
 *
 * @author admin
 * @since 2024-04-19
 */
@Service
public class UserPermBaseServiceImpl extends ServiceImpl<UserPermMapper, TUserPerm> implements UserPermBaseService {

}
