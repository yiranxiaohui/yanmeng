package com.yanmeng.common.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.entity.bo.PermBO;
import com.yanmeng.common.mapper.PermMapper;
import com.yanmeng.common.service.PermService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
public class PermServiceImpl extends ServiceImpl<PermMapper, PermBO> implements PermService {

}
