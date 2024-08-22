package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.AddCourseRequest;
import com.yanmeng.common.domain.dto.UpdateCourseRequest;
import com.yanmeng.common.domain.entity.TCourse;

import java.util.List;

public interface CourseService {

    /**
     * 获取课程列表
     * @return
     */
    List<TCourse> getCourseList();

    List<TCourse> getRecommend();

    TCourse getCourseById(Long courseId);

    void add(AddCourseRequest addCourseRequest);

    boolean deleteById(Long courseId);

    boolean update(UpdateCourseRequest updateCourseRequest);
}
