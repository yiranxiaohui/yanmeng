package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.paginate.Page;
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
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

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
        QueryWrapper queryWrapper = new QueryWrapper();
        if(StringUtils.hasLength(keyword)) queryWrapper.like("name", keyword);
        List<School> schoolList = new ArrayList<>();
        List<TSchool> list = schoolBaseService.list(queryWrapper);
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
    public List<School> getSchoolListByType(Integer page, Integer size, String keyword) {
        QueryWrapper queryWrapper = new QueryWrapper().eq("is_graduate_school", true);
        if(StringUtils.hasLength(keyword)) queryWrapper.like("name", keyword);
        Page<TSchool> paged = schoolBaseService.page(Page.of(page, size), queryWrapper);
        List<TSchool> list = paged.getRecords();
        return toSchoolList(list);
    }

    @Override
    public Page<School> getSchoolListForPage(Integer page, Integer size, String keyword) {
        QueryWrapper queryWrapper = new QueryWrapper().eq("is_graduate_school", true);
        if(StringUtils.hasLength(keyword)) queryWrapper.like("name", keyword);
        Page<TSchool> paged = schoolBaseService.page(Page.of(page, size), queryWrapper);
        return toPage(paged);
    }

    @Override
    public School getSchoolInfo(Long id) {
        TSchool school = schoolBaseService.getById(id);
        return toSchool(school);
    }

    @Override
    public Page<School> getSchoolPage(Integer pageNumber, Integer pageSize) {
        Page<TSchool> list = schoolBaseService.page(Page.of(pageNumber, pageSize));
        return toPage(list);
    }

    public Page<School> toPage(Page<TSchool> page) {
        Page<School> schoolPage = new Page<>();
        schoolPage.setRecords(toSchoolList(page.getRecords()));
        schoolPage.setPageNumber(page.getPageNumber());
        schoolPage.setPageSize(page.getPageSize());
        schoolPage.setTotalPage(page.getTotalPage());
        schoolPage.setTotalRow(page.getTotalRow());
        return schoolPage;
    }

    public List<School> toSchoolList(List<TSchool> tSchoolList){
        if(CollectionUtils.isEmpty(tSchoolList)) return null;
        List<School> schoolList = new ArrayList<>();
        tSchoolList.forEach(i -> {
            schoolList.add(toSchool((i)));
        });
        return schoolList;
    }

    public School toSchool(TSchool tSchool){
        if(ObjectUtils.isEmpty(tSchool)) return null;
        return School.builder()
                .id(tSchool.getId())
                .name(tSchool.getName())
                .type(tSchool.getType())
                .level(tSchool.getLevel())
                .alpha(tSchool.getAlpha())
                .badgeUrl(tSchool.getBadgeUrl())
                .province(tSchool.getProvince())
                .is985(tSchool.getIs985())
                .is211(tSchool.getIs211())
                .isGood(tSchool.getIsGood())
                .introduction(tSchool.getIntroduction())
                .scholarship(tSchool.getScholarship())
                .build();
    }
}
