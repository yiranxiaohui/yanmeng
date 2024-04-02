package com.yanmeng.framework.service.impl;

import com.qiniu.http.Response;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.Region;
import com.qiniu.storage.UploadManager;
import com.qiniu.util.Auth;
import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.MinioUtils;
import com.yanmeng.framework.service.UploadService;
import com.yanmeng.generator.base.service.UserBaseService;
import com.yanmeng.generator.domain.entity.TUser;
import io.minio.ObjectWriteResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * DATETIME: 2023/12/23 17:36
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
public class UploadServiceImpl implements UploadService {
    @Value("${safety.qiniu.accessKey}")
    private String accessKey;
    @Value("${safety.qiniu.secretKey}")
    private String secretKey;
    @Value("${safety.qiniu.bucketName}")
    private String bucketName;
    @Value("${safety.qiniu.domain}")
    private String domain;
    private final UserBaseService userBaseService;
    private final MinioUtils minioUtils;
    private final MinioConfiguration minioConfig;

    @Override
    public void uploadAvatarByBytes(Long userId, MultipartFile data) {
        // 文件路径
        String avatar = "avatar/"+userId;
        // 创建认证对象
        Auth auth = Auth.create(accessKey, secretKey);
        // 获取上传token
        String upToken = auth.uploadToken(bucketName, avatar);
        Configuration cfg = new Configuration(Region.huanan());
        // 指定上传分片版本
        cfg.resumableUploadAPIVersion = Configuration.ResumableUploadAPIVersion.V2;
        UploadManager uploadManager = new UploadManager(cfg);
        try{
            Response put = uploadManager.put(data.getBytes(), avatar, upToken);
            // 校验是否上传成功
            if(!put.isOK()) throw new GlobalException(Status.UPLOADERROR);
            // 头像地址
            String avatarUrl = domain + "/" + avatar;
            // 更新到数据库
//            boolean update = userService.updateById(new UserBO(userId, avatarUrl));
//            if(!update) throw new GlobalException(Status.UPLOADERROR);
        } catch (IOException e) {
            throw new GlobalException(Status.UPLOADERROR);
        }
    }

    @Override
    @Transactional
    public void uploadAvatarByBase64(Long userId, String avatar) {
        String str = avatar.substring(avatar.indexOf(",") + 1);
        String avatarUrl = "/avatar/" + userId;
        ObjectWriteResponse response = minioUtils.uploadImage(minioConfig.getBucketName(), str, avatarUrl);
        boolean update = userBaseService.updateById(TUser.builder().id(userId).avatar(minioConfig.getEndpoint() +"/"+ minioConfig.getBucketName() + avatarUrl + ".jpg").build());
        if(response == null || !update) throw new GlobalException(Status.UPLOADERROR);
    }
}