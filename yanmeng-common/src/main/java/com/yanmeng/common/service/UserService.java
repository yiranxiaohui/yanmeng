package com.yanmeng.common.service;

import com.mybatisflex.core.service.IService;
import com.yanmeng.common.entity.bo.UserBO;

/**
 * 用户表 服务层。
 *
 * @author admin
 * @since 2023-12-23
 */
public interface UserService extends IService<UserBO> {
    void setUserAavtar(UserBO user);
    UserBO getUserInfo(Long userId);
}
