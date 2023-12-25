package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.PermBO;
import com.yanmeng.generator.mapper.PermMapper;
import com.yanmeng.generator.base.service.PermBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2023-12-25
 */
@Service
public class PermBaseServiceImpl extends ServiceImpl<PermMapper, PermBO> implements PermBaseService {

}
