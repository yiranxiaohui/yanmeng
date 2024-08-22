package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TCourseVideo;
import com.yanmeng.common.base.mapper.CourseVideoBaseMapper;
import com.yanmeng.common.base.service.CourseVideoBaseService;
import org.springframework.stereotype.Service;

/**
 * 课程视频表 服务层实现。
 *
 * @author admin
 * @since 2024-08-22
 */
@Service
public class CourseVideoBaseServiceImpl extends ServiceImpl<CourseVideoBaseMapper, TCourseVideo> implements CourseVideoBaseService {

}
