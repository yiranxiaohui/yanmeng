package com.yiran.yanmeng.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qiniu.http.Response;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.Region;
import com.qiniu.storage.UploadManager;
import com.qiniu.storage.model.DefaultPutRet;
import com.qiniu.util.Auth;
import com.yiran.yanmeng.entity.TUser;
import com.yiran.yanmeng.exception.GlobalException;
import com.yiran.yanmeng.response.Result;
import com.yiran.yanmeng.response.Status;
import com.yiran.yanmeng.service.TUserService;
import com.yiran.yanmeng.service.impl.TUserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * DATETIME: 2023/12/13 22:33
 * USER: admin
 **/
@RestController
@RequestMapping("/upload")
@Slf4j
public class UploadController {

    @Value("${safety.qiniu.accessKey}")
    private String accessKey;
    @Value("${safety.qiniu.secretKey}")
    private String secretKey;
    @Value("${safety.qiniu.bucketName}")
    private String bucketName;
    @Value("${safety.qiniu.domain}")
    private String domain;
    private final TUserService tUserService;



    @PostMapping("/avatar")
    public Result<String> upload(MultipartFile file, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String avatar = "avatar/"+userId;
        Auth auth = Auth.create(accessKey, secretKey);
        String upToken = auth.uploadToken(bucketName, avatar);
        Configuration cfg = new Configuration(Region.huanan());
//        cfg.resumableUploadAPIVersion = Configuration.ResumableUploadAPIVersion.V2;// 指定分片上传版本
        UploadManager uploadManager = new UploadManager(cfg);
        try{
            Response put = uploadManager.put(file.getBytes(), avatar, upToken);
            if(put.isOK()){
                boolean update = tUserService.update(new UpdateWrapper<TUser>().eq("user_id", userId).set("avatar", domain + "/" + avatar));
                return update ? Result.ok(Status.UPLOADSUCCESS.getMsg()) : Result.fail(Status.UPLOADERROR.getMsg());
            }
        } catch (IOException e) {
            log.error(e.getMessage());
            throw new GlobalException(Status.UPLOADERROR);
        }
        return Result.fail(Status.UPLOADERROR.getMsg());
    }

    @Autowired
    public UploadController(TUserService tUserService) {
        this.tUserService = tUserService;
    }
}
