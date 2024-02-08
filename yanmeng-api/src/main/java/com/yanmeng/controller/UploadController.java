package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.framework.service.UploadService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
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
@Tag(name = "上传接口")
public class UploadController {
    private final UploadService uploadService;
    private final HttpServletRequest request;

    /**
     * 头像上传
     * @param file
     * @return Result<String>
     */
    @PostMapping("/avatar")
    public Result<String> upload(MultipartFile file) {
        Long userId = (Long) request.getAttribute("userId");
        uploadService.uploadAvatarByBytes(userId, file);
        return Result.ok(Status.UPLOADSUCCESS.getMsg());
    }

    @Autowired
    public UploadController(UploadService uploadService, HttpServletRequest request) {
        this.uploadService = uploadService;
        this.request = request;
    }
}
