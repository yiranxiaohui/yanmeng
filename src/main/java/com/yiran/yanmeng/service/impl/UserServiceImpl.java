package com.yiran.yanmeng.service.impl;

import com.qiniu.util.Auth;
import com.yiran.yanmeng.config.QiniuConfiguration;
import com.yiran.yanmeng.entity.TUser;
import com.yiran.yanmeng.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * DATETIME: 2023/12/16 21:36
 * USER: admin
 **/
@Service
@Primary
@Slf4j
public class UserServiceImpl implements UserService {
    private final QiniuConfiguration qiniuConfiguration;
    @Override
    public void setUserAavtar(TUser user) {
        Auth auth = Auth.create(qiniuConfiguration.getAccessKey(), qiniuConfiguration.getSecretKey());
        String avatarUrl = auth.privateDownloadUrl(user.getAvatar(), 3600 * 24);
        user.setAvatar(avatarUrl);
//        log.info(user.getUserId() + " = " + avatarUrl);
    }

    @Autowired
    public UserServiceImpl(QiniuConfiguration qiniuConfiguration) {
        this.qiniuConfiguration = qiniuConfiguration;
    }
}
