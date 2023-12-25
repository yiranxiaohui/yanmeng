package com.yanmeng.common.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.qiniu.util.Auth;
import com.yanmeng.common.config.QiniuConfiguration;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.entity.bo.UserBO;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.mapper.UserMapper;
import com.yanmeng.common.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserBO> implements UserService {
    private final QiniuConfiguration qiniuConfiguration;

    @Override
    public void setUserAavtar(UserBO user) {
        Auth auth = Auth.create(qiniuConfiguration.getAccessKey(), qiniuConfiguration.getSecretKey());
        String avatarUrl = auth.privateDownloadUrl(user.getAvatar(), 3600 * 24);
        user.setAvatar(avatarUrl);
    }

    @Override
    public UserBO getUserInfo(Long userId) {
        if(null == userId) throw new GlobalException(Status.USERPARAMERROR);
        UserBO user = getById(userId);
        if(null == user) throw new GlobalException(Status.USERNOTFOUND);
        setUserAavtar(user);
        return user;
    }

    @Autowired
    public UserServiceImpl(QiniuConfiguration qiniuConfiguration) {
        this.qiniuConfiguration = qiniuConfiguration;
    }
}
