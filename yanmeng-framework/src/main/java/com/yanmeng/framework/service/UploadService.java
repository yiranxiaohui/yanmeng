package com.yanmeng.framework.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * DATETIME: 2023/12/23 17:36
 * USER: admin
 **/
public interface UploadService {

    void uploadAvatarByBytes(Long userId, MultipartFile data);

    void uploadAvatarByBase64(String avatar);

    void uploadAvatar(MultipartFile avatar);

    String uploadFileByOSS(MultipartFile file);
}
