package com.yanmeng.service;

import com.yanmeng.generator.entity.bo.StudyRoomBO;

import java.util.List;

/**
 * DATETIME: 2023/12/25 16:58
 * USER: admin
 **/
public interface StudyRoomService {
    List<StudyRoomBO> getStudyRoomList();

    StudyRoomBO getStudyRoom(int stId);
}
