package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.Subject;

import java.util.List;

public interface SubjectService {
    List<Subject> getSubjectList();

    List<Subject> getSubjectBySubjectId(Long subjectId);
}
