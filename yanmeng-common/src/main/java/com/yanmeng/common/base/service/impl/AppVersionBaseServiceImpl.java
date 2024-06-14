package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TAppVersion;
import com.yanmeng.common.base.mapper.AppVersionBaseMapper;
import com.yanmeng.common.base.service.AppVersionBaseService;
import org.springframework.stereotype.Service;

/**
 * APP版本表 服务层实现。
 *
 * @author admin
 * @since 2024-06-14
 */
@Service
public class AppVersionBaseServiceImpl extends ServiceImpl<AppVersionBaseMapper, TAppVersion> implements AppVersionBaseService {

}
