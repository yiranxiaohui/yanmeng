package com.yanmeng.controller;

import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.UploadDTO;
import com.yanmeng.common.utils.MinioUtils;
import com.yanmeng.framework.service.UploadService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * DATETIME: 2023/12/13 22:33
 * USER: admin
 **/
@RestController
@RequestMapping("/upload")
@Tag(name = "上传接口")
@RequiredArgsConstructor
@Slf4j
public class UploadController {
    private final UploadService uploadService;
    private final MinioUtils minioUtils;
    private final MinioConfiguration minioConfig;
    private final HttpServletRequest request;

    @PostMapping("/avatar")
    public Result<String> uploadAvatar(@RequestParam("avatar") MultipartFile avatar) {
        uploadService.uploadAvatar(avatar);
        System.out.println("avatar = " + avatar);
        return Result.ok(Status.UPLOADSUCCESS);
    }

    @PostMapping("/file")
    public Result<String> uploadFile(@RequestParam("file") MultipartFile file) {
        Long userId = (Long) request.getAttribute("userId");
        //文件名
        String newFileName = "avatar/"+ userId + ".png";
        //类型
        String contentType = file.getContentType();
        minioUtils.uploadFile(minioConfig.getUrl(), file, newFileName, contentType);
        return Result.ok(Status.UPLOADSUCCESS.getMsg());
    }

    @GetMapping("/getUrl")
    public Result<String> getFileUrl(){
        String url = minioUtils.getPresignedObjectUrl(minioConfig.getBucketName(), "avatar/45714692509696.jpg");
        return Result.ok(Status.SUCCESS, url);
    }
    @PostMapping("/image")
    public Result<String> uploadFileByOSS(@RequestParam("image") MultipartFile file) {
        log.info("文件上传:{}", file);
        String url = uploadService.uploadFileByOSS(file);
        return Result.ok(Status.UPLOADSUCCESS.getMsg(), url);
    }
}
