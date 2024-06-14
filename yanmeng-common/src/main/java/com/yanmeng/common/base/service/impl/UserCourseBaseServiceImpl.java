package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserCourse;
import com.yanmeng.common.base.mapper.UserCourseBaseMapper;
import com.yanmeng.common.base.service.UserCourseBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户课程表 服务层实现。
 *
 * @author admin
 * @since 2024-06-14
 */
@Service
public class UserCourseBaseServiceImpl extends ServiceImpl<UserCourseBaseMapper, TUserCourse> implements UserCourseBaseService {

}
