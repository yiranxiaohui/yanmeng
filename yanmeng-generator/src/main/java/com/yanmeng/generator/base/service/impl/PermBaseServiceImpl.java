package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TPerm;
import com.yanmeng.generator.mapper.PermMapper;
import com.yanmeng.generator.base.service.PermBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2024-02-14
 */
@Service
public class PermBaseServiceImpl extends ServiceImpl<PermMapper, TPerm> implements PermBaseService {

}
