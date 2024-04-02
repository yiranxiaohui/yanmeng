package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TMenuRole;
import com.yanmeng.generator.mapper.MenuRoleMapper;
import com.yanmeng.generator.base.service.MenuRoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 菜单角色表 服务层实现。
 *
 * @author admin
 * @since 2024-04-02
 */
@Service
public class MenuRoleBaseServiceImpl extends ServiceImpl<MenuRoleMapper, TMenuRole> implements MenuRoleBaseService {

}
