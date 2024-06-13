package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.AppVersionBaseService;
import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.Version;
import com.yanmeng.common.domain.entity.TAppVersion;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.MinioUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.VersionService;
import io.minio.ObjectWriteResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class VersionServiceImpl implements VersionService {
    private final AppVersionBaseService appVersionBaseService;
    private final MinioUtils minioUtils;
    private final MinioConfiguration minioConfig;
    @Override
    public Version check(String currentVersion) {
        TAppVersion latestVersion = appVersionBaseService.getOne(new QueryWrapper().orderBy("upload_time", false).limit(1));
        Version version = toVersion(latestVersion);
        log.info("当前版本：{}，最新版本：{}", currentVersion, latestVersion);
        boolean update = judgeIsLatest(currentVersion, latestVersion.getVersion());
        version.setIsLatest(update);
        log.info("是否是最新版：{}", update);
        return version;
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

    @Override
    public String getUrl() {
        TAppVersion latestVersion = appVersionBaseService.getOne(new QueryWrapper().orderBy("upload_time", false).limit(1));
        String url = minioConfig.getEndpoint() + "/" + minioConfig.getBucketName() + "/version/" + latestVersion.getVersion() + ".apk";
        System.out.println("url = " + url);
        return url;
    }

    public boolean judgeIsLatest(String currentVersion, String latestVersion){
        currentVersion = "1.0.11";
        latestVersion = "1.0.12";
        if(org.springframework.util.StringUtils.hasText(currentVersion) && org.springframework.util.StringUtils.hasText(latestVersion)){
            String[] current = currentVersion.split("\\.");
            String[] latest = latestVersion.split("\\.");
            for (int i = 0; i < latest.length && i < current.length; i++) {
//                System.out.println("i = " + latest[i].compareTo(current[i]));
                if(latest[i].compareTo(current[i]) > 0){
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public Version toVersion(TAppVersion tAppVersion){
        return Version.builder()
                .version(tAppVersion.getVersion())
                .content(tAppVersion.getContent())
                .updateTime(tAppVersion.getUploadTime())
                .build();
    }
}
