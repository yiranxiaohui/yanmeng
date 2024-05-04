package com.yanmeng.framework.service.impl;

import com.yanmeng.common.base.service.SubjectBaseService;
import com.yanmeng.common.domain.dto.Subject;
import com.yanmeng.common.domain.entity.TSubject;
import com.yanmeng.framework.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {
    private final SubjectBaseService subjectBaseService;

    @Override
    public List<Subject> getSubjectList() {
        List<Subject> subjectList = new ArrayList<>();
        Map<Long, Subject> map = new HashMap<>();
        List<TSubject> tSubjectList = subjectBaseService.list();
        if(CollectionUtils.isEmpty(tSubjectList)) return null;
        tSubjectList.sort(Comparator.comparing(TSubject::getLevel));
        tSubjectList.forEach(i -> {
            Subject subject = Subject.builder()
                    .id(i.getId())
                    .name(i.getName())
                    .picture(i.getPicture())
                    .child(new ArrayList<>())
                    .build();
            if(i.getLevel() == 0) subjectList.add(subject);
            else{
                Subject parent = map.get(i.getParentId());
                if(!ObjectUtils.isEmpty(parent)) parent.getChild().add(subject);
            }
            map.put(i.getId(), subject);
        });
        return subjectList;
    }

    @Override
    public List<Subject> getSubjectBySubjectId(Long subjectId) {
        List<Subject> subjectList = new ArrayList<>();
        Map<Long, Subject> map = new HashMap<>();
        List<TSubject> tSubjectList = subjectBaseService.list();
        if(CollectionUtils.isEmpty(tSubjectList)) return null;
        tSubjectList.sort(Comparator.comparing(TSubject::getLevel));
        tSubjectList.forEach(i -> {
            Subject subject = Subject.builder()
                    .id(i.getId())
                    .name(i.getName())
                    .child(new ArrayList<>())
                    .build();
            if(Objects.equals(i.getId(), subjectId)) subjectList.add(subject);
            else{
                Subject parent = map.get(i.getParentId());
                if(!ObjectUtils.isEmpty(parent)) parent.getChild().add(subject);
            }
            map.put(i.getId(), subject);
        });
        return subjectList;
    }
}
