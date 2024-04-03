package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TCourse;
import com.yanmeng.generator.mapper.CourseMapper;
import com.yanmeng.generator.base.service.CourseBaseService;
import org.springframework.stereotype.Service;

/**
 * 课程表 服务层实现。
 *
 * @author admin
 * @since 2024-04-02
 */
@Service
public class CourseBaseServiceImpl extends ServiceImpl<CourseMapper, TCourse> implements CourseBaseService {

}
