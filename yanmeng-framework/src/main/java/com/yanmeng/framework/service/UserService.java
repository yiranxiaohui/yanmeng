package com.yanmeng.framework.service;

import com.yanmeng.generator.domain.entity.TUser;

/**
 * 用户表 服务层。
 *
 * @author admin
 * @since 2023-12-23
 */
public interface UserService {
    void setUserAavtar(TUser user);
    TUser getUserInfo(Long userId);
}
