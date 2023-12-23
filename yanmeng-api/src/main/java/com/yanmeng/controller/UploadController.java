package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.service.UploadService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * DATETIME: 2023/12/13 22:33
 * USER: admin
 **/
@RestController
@RequestMapping("/upload")
public class UploadController {
    private final UploadService uploadService;

    @PostMapping("/avatar")
    public Result<String> upload(MultipartFile file, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        uploadService.uploadAvatarByBytes(userId, file);
        return Result.ok(Status.UPLOADSUCCESS.getMsg());
    }

    @Autowired
    public UploadController(UploadService uploadService) {
        this.uploadService = uploadService;
    }
}
