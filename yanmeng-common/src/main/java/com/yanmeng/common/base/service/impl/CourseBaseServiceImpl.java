package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TCourse;
import com.yanmeng.common.base.mapper.CourseBaseMapper;
import com.yanmeng.common.base.service.CourseBaseService;
import org.springframework.stereotype.Service;

/**
 * 课程表 服务层实现。
 *
 * @author admin
 * @since 2024-08-12
 */
@Service
public class CourseBaseServiceImpl extends ServiceImpl<CourseBaseMapper, TCourse> implements CourseBaseService {

}
