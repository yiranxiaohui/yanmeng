package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.StudyRoomBaseService;
import com.yanmeng.framework.service.StudyRoomService;
import com.yanmeng.common.domain.entity.TStudyRoom;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * DATETIME: 2023/12/25 16:58
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
public class StudyRoomServiceImpl implements StudyRoomService {
    private final StudyRoomBaseService studyRoomBaseService;

    @Override
    public List<TStudyRoom> getStudyRoomList() {
        return studyRoomBaseService.list();
    }

    @Override
    public TStudyRoom getStudyRoom(Long stId) {
        return studyRoomBaseService.getOne(new QueryWrapper().eq("st_id", stId));
    }
}
