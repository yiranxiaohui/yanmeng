package com.yanmeng.service.impl;

import com.yanmeng.generator.base.service.StudyRoomBaseService;
import com.yanmeng.generator.entity.bo.StudyRoomBO;
import com.yanmeng.service.StudyRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * DATETIME: 2023/12/25 16:58
 * USER: admin
 **/
@Service
public class StudyRoomServiceImpl implements StudyRoomService {
    private final StudyRoomBaseService studyRoomBaseService;

    @Override
    public List<StudyRoomBO> getStudyRoomList() {
        return studyRoomBaseService.list();
    }

    @Autowired
    public StudyRoomServiceImpl(StudyRoomBaseService studyRoomBaseService) {
        this.studyRoomBaseService = studyRoomBaseService;
    }
}
