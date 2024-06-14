package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserPrefTypes;
import com.yanmeng.common.base.mapper.UserPrefTypesBaseMapper;
import com.yanmeng.common.base.service.UserPrefTypesBaseService;
import org.springframework.stereotype.Service;

/**
 *  服务层实现。
 *
 * @author admin
 * @since 2024-06-14
 */
@Service
public class UserPrefTypesBaseServiceImpl extends ServiceImpl<UserPrefTypesBaseMapper, TUserPrefTypes> implements UserPrefTypesBaseService {

}
