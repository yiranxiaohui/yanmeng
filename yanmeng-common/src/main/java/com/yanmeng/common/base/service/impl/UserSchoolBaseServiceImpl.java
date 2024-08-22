package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserSchool;
import com.yanmeng.common.base.mapper.UserSchoolBaseMapper;
import com.yanmeng.common.base.service.UserSchoolBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户学校表 服务层实现。
 *
 * @author admin
 * @since 2024-08-22
 */
@Service
public class UserSchoolBaseServiceImpl extends ServiceImpl<UserSchoolBaseMapper, TUserSchool> implements UserSchoolBaseService {

}
