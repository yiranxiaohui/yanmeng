package com.yanmeng.framework.service.impl;

import com.qiniu.util.Auth;
import com.yanmeng.common.config.QiniuConfiguration;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.generator.base.service.UserBaseService;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.generator.entity.bo.UserBO;
import com.yanmeng.framework.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
public class UserServiceImpl implements UserService {
    private final QiniuConfiguration qiniuConfiguration;
    private final UserBaseService userBaseService;

    @Override
    public void setUserAavtar(UserBO user) {
        Auth auth = Auth.create(qiniuConfiguration.getAccessKey(), qiniuConfiguration.getSecretKey());
        String avatarUrl = auth.privateDownloadUrl(user.getAvatar(), 3600 * 24);
        user.setAvatar(avatarUrl);
    }

    @Override
    public TUser getUserInfo(Long userId) {
        if(null == userId) throw new GlobalException(Status.USERPARAMERROR);
        TUser user = userBaseService.getById(userId);
        if(null == user) throw new GlobalException(Status.USERNOTFOUND);
//        setUserAavtar(user);
        return user;
    }

    @Autowired
    public UserServiceImpl(QiniuConfiguration qiniuConfiguration, UserBaseService userBaseService) {
        this.qiniuConfiguration = qiniuConfiguration;
        this.userBaseService = userBaseService;
    }
}
