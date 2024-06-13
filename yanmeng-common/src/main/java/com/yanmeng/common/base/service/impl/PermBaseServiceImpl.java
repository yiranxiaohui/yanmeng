package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TPerm;
import com.yanmeng.common.base.mapper.PermBaseMapper;
import com.yanmeng.common.base.service.PermBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2024-06-13
 */
@Service
public class PermBaseServiceImpl extends ServiceImpl<PermBaseMapper, TPerm> implements PermBaseService {

}
