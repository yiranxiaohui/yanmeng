package com.yanmeng.framework.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.CourseBaseService;
import com.yanmeng.common.base.service.UserViewingHistoryBaseService;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.AddCourseRequest;
import com.yanmeng.common.domain.dto.UpdateCourseRequest;
import com.yanmeng.common.domain.entity.TUserViewingHistory;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.RecommendUtils;
import com.yanmeng.framework.service.CourseService;
import com.yanmeng.common.domain.entity.TCourse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseBaseService courseBaseService;
    private final UserViewingHistoryBaseService userViewingHistoryBaseService;
    private final HttpServletRequest request;
    @Override
    public List<TCourse> getCourseList() {
        List<TCourse> list = courseBaseService.list();
        return list;
    }

    @Override
    public List<TCourse> getRecommend() {
        Long userId = (Long) request.getAttribute("userId");
        List<TUserViewingHistory> tUserViewingHistoryList = userViewingHistoryBaseService.list(new QueryWrapper().eq("user_id", userId));
        if(CollectionUtils.isEmpty(tUserViewingHistoryList)){
            List<TCourse> list = courseBaseService.list();
            if(CollectionUtils.isEmpty(list)) throw new GlobalException(Status.COURSENOTFOUND);
            List<Long> ids = RecommendUtils.randomSelect(list.stream().map(TCourse::getId).toList(), 2);
            return courseBaseService.listByIds(ids);
        }
        return null;
    }

    @Override
    public TCourse getCourseById(Long courseId) {
        return courseBaseService.getById(courseId);
    }

    @Override
    public void add(AddCourseRequest addCourseRequest) {
        TCourse tCourse = BeanUtil.copyProperties(addCourseRequest, TCourse.class);
        tCourse.setCreateTime(LocalDateTime.now());
        tCourse.setUpdateTime(LocalDateTime.now());
        courseBaseService.save(tCourse);
    }

    @Override
    public boolean deleteById(Long courseId) {
        return courseBaseService.removeById(courseId);
    }

    @Override
    public boolean update(UpdateCourseRequest updateCourseRequest) {
        TCourse tCourse = BeanUtil.copyProperties(updateCourseRequest, TCourse.class);
        tCourse.setUpdateTime(LocalDateTime.now());
        return courseBaseService.update(tCourse, new QueryWrapper().eq("id", tCourse.getId()));
    }
}
