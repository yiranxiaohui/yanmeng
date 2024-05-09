package com.yanmeng.framework.service;

import com.mybatisflex.core.paginate.Page;
import com.yanmeng.common.domain.dto.Reply;
import com.yanmeng.common.domain.dto.School;
import com.yanmeng.common.domain.entity.TSchool;

import java.util.List;

public interface SchoolService {

    String getSchoolNameByUserId(Long userId);

    List<School> getSchoolNameByKeyword(String keyword);

    List<School> getSchoolList();

    TSchool getSchoolBySchoolId(Long schoolId);

    void updateUserSchool(Long userId, Long schoolId);

//    List<School> getSchoolListByType();

    List<School> getSchoolListByType(Integer page, Integer size, String keyword);
    Page<School> getSchoolListForPage(Integer page, Integer size, String keyword);

    School getSchoolInfo(Long id);

    Page<School> getSchoolPage(Integer pageNumber, Integer pageSize);

    Reply predictedScore(String schoolName, String specialName);

    String getSchoolBadge(String schoolName);
}
