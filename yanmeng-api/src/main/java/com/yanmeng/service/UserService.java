package com.yanmeng.service;

import com.yanmeng.generator.entity.bo.UserBO;

/**
 * 用户表 服务层。
 *
 * @author admin
 * @since 2023-12-23
 */
public interface UserService {
    void setUserAavtar(UserBO user);
    UserBO getUserInfo(Long userId);
}
