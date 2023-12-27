package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.generator.entity.bo.StudyRoomBO;
import com.yanmeng.service.StudyRoomService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * DATETIME: 2023/12/25 16:14
 * USER: admin
 **/
@RestController
@RequestMapping("/st")
public class StudyRoomController {
    private final StudyRoomService studyRoomService;
    private final HttpServletRequest request;

    @GetMapping("/list")
    public Result<List<StudyRoomBO>> getStudyRoomList(){
        List<StudyRoomBO> list = studyRoomService.getStudyRoomList();
        return Result.ok(Status.SELECTSUCCESS.getMsg(), list);
    }

    @GetMapping()
    public Result<StudyRoomBO> getStudyRoom(@RequestParam int stId){
        StudyRoomBO studyRoom = studyRoomService.getStudyRoom(stId);
        return Result.ok(Status.SELECTSUCCESS.getMsg(), studyRoom);
    }

    @Autowired
    public StudyRoomController(StudyRoomService studyRoomService, HttpServletRequest request) {
        this.studyRoomService = studyRoomService;
        this.request = request;
    }
}
