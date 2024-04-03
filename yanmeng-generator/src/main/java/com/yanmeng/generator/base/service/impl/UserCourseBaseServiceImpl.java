package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TUserCourse;
import com.yanmeng.generator.mapper.UserCourseMapper;
import com.yanmeng.generator.base.service.UserCourseBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户课程表 服务层实现。
 *
 * @author admin
 * @since 2024-04-02
 */
@Service
public class UserCourseBaseServiceImpl extends ServiceImpl<UserCourseMapper, TUserCourse> implements UserCourseBaseService {

}
