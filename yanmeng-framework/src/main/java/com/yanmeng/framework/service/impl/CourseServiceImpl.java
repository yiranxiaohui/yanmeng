package com.yanmeng.framework.service.impl;

import com.yanmeng.framework.service.CourseService;
import com.yanmeng.generator.base.service.CourseBaseService;
import com.yanmeng.generator.domain.entity.TCourse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseBaseService courseBaseService;
    @Override
    public List<TCourse> getCourseList() {
        List<TCourse> list = courseBaseService.list();
        return list;
    }
}
