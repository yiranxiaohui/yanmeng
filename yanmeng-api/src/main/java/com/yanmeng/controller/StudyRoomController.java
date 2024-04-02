package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.framework.service.StudyRoomService;
import com.yanmeng.generator.domain.entity.TStudyRoom;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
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
@Tag(name = "自习室接口")
@RequiredArgsConstructor
public class StudyRoomController {
    private final StudyRoomService studyRoomService;

    @GetMapping("/list")
    public Result<List<TStudyRoom>> getStudyRoomList(){
        List<TStudyRoom> list = studyRoomService.getStudyRoomList();
        return Result.ok(Status.SELECTSUCCESS.getMsg(), list);
    }

    @GetMapping("")
    public Result<TStudyRoom> getStudyRoom(@RequestParam("stId") Long stId){
        TStudyRoom studyRoom = studyRoomService.getStudyRoom(stId);
        return Result.ok(Status.SELECTSUCCESS.getMsg(), studyRoom);
    }
}
