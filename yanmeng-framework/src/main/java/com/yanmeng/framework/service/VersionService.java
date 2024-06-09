package com.yanmeng.framework.service;

import com.yanmeng.common.domain.entity.TAppVersion;
import org.springframework.web.multipart.MultipartFile;

public interface VersionService {
    TAppVersion check(String currentVersion);

    void upload(MultipartFile file, String version, String content);
}
