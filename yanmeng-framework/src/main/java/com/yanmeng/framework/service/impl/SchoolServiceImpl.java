package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.SchoolBaseService;
import com.yanmeng.common.base.service.UserSchoolBaseService;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.School;
import com.yanmeng.common.domain.entity.TSchool;
import com.yanmeng.common.domain.entity.TUserSchool;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.framework.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements SchoolService {
    private final UserSchoolBaseService userSchoolBaseService;
    private final SchoolBaseService schoolBaseService;

    public String getSchoolNameByUserId(Long userId){
        TUserSchool userSchool = userSchoolBaseService.getOne(new QueryWrapper().eq("user_id", userId));
        if(ObjectUtils.isEmpty(userSchool)) return "";
        TSchool school = schoolBaseService.getById(userSchool.getSchoolId());
        if(ObjectUtils.isEmpty(school)) return "";
        return school.getName();
    }

    @Override
    public List<School> getSchoolNameByKeyword(String keyword) {
        List<School> schoolList = new ArrayList<>();
        List<TSchool> list = schoolBaseService.list(new QueryWrapper().like("name", keyword));
        list.forEach(i -> {
            School school = new School(i);
            schoolList.add(school);
        });
        return schoolList;
    }

    @Override
    public List<School> getSchoolList() {
        List<School> schoolList = new ArrayList<>();
        List<TSchool> list = schoolBaseService.list();
        list.forEach(i -> {
            School school = new School(i);
            schoolList.add(school);
        });
        return schoolList;
    }

    @Override
    public TSchool getSchoolBySchoolId(Long schoolId) {
        TSchool school = schoolBaseService.getById(schoolId);
        return school;
    }

    @Override
    public void updateUserSchool(Long userId, Long schoolId) {
        TUserSchool tUserSchool = TUserSchool.builder().userId(userId).schoolId(schoolId).build();
        TUserSchool userSchool = userSchoolBaseService.getById(userId);
        boolean update;
        if(ObjectUtils.isEmpty(userSchool)) update = userSchoolBaseService.save(tUserSchool);
        else update =  userSchoolBaseService.updateById(tUserSchool);
        if(!update) throw new GlobalException(Status.UPDATEERROR);
    }

    @Override
    public List<School> getSchoolListByType() {
        return null;
    }

}
