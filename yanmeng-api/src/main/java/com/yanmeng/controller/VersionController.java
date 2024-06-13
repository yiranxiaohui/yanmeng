package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.UploadFileDTO;
import com.yanmeng.common.domain.dto.Version;
import com.yanmeng.common.domain.entity.TAppVersion;
import com.yanmeng.framework.service.VersionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/version")
@RequiredArgsConstructor
public class VersionController {
    private final VersionService versionService;

    @GetMapping("/check")
    public Result<Version> check(@RequestParam("currentVersion") String currentVersion){
        Version check = versionService.check(currentVersion);
        return Result.ok(Status.SUCCESS, check);
    }

    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file, @RequestParam("version") String version, @RequestParam("content") String content){
        versionService.upload(file, version, content);
        return Result.ok(Status.UPLOADSUCCESS);
    }

    @GetMapping("/url")
    public Result<String> getUrl(){
        String url = versionService.getUrl();
        return Result.ok(Status.SUCCESS, url);
    }

}
