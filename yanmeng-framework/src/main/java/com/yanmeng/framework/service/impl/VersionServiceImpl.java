package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.AppVersionBaseService;
import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.entity.TAppVersion;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.MinioUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.VersionService;
import io.minio.ObjectWriteResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VersionServiceImpl implements VersionService {
    private final AppVersionBaseService appVersionBaseService;
    private final MinioUtils minioUtils;
    private final MinioConfiguration minioConfig;
    @Override
    public TAppVersion check(String currentVersion) {
        TAppVersion latestVersion = appVersionBaseService.getOne(new QueryWrapper().orderBy("upload_time", false).limit(1));

        return latestVersion;
    }

    @Override
    public void upload(MultipartFile file, String version, String content) {
        // 文件名
        String fileName = file.getOriginalFilename();
        String newFileName = "version/"+ version + "." + StringUtils.substringAfterLast(fileName, ".");
        //类型
        String contentType = file.getContentType();
        ObjectWriteResponse response = minioUtils.uploadFile(minioConfig.getBucketName(), file, newFileName, contentType);
        if(ObjectUtils.isEmpty(response)){
            throw new GlobalException(Status.UPLOADERROR);
        }else{
            TAppVersion tAppVersion = TAppVersion.builder().id(SnowflakeUtils.createId()).content(content).version(version).uploadTime(LocalDateTime.now()).build();
            appVersionBaseService.save(tAppVersion);
        }
    }
}
