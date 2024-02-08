package com.yanmeng.framework.service;

import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.generator.entity.bo.UserBO;

/**
 * 用户表 服务层。
 *
 * @author admin
 * @since 2023-12-23
 */
public interface UserService {
    void setUserAavtar(UserBO user);
    TUser getUserInfo(Long userId);
}
