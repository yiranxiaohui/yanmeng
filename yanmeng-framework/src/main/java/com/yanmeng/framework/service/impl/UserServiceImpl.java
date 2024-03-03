package com.yanmeng.framework.service.impl;

import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.config.QiniuConfiguration;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.generator.base.service.UserBaseService;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.framework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final QiniuConfiguration qiniuConfiguration;
    private final UserBaseService userBaseService;
    private final MinioConfiguration minioConfig;

    @Override
    public void setUserAavtar(TUser user) {
//        Auth auth = Auth.create(qiniuConfiguration.getAccessKey(), qiniuConfiguration.getSecretKey());
        String avatarUrl = minioConfig.getEndpoint() + "/" + minioConfig.getBucketName() + user.getAvatar();
        user.setAvatar(avatarUrl);
    }

    @Override
    public TUser getUserInfo(Long userId) {
        if(null == userId) throw new GlobalException(Status.USERPARAMERROR);
        TUser user = userBaseService.getById(userId);
        if(null == user) throw new GlobalException(Status.USERNOTFOUND);
        setUserAavtar(user);
        return user;
    }
}
