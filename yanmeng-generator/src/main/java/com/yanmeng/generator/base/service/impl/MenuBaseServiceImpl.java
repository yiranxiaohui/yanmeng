package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TMenu;
import com.yanmeng.generator.mapper.MenuMapper;
import com.yanmeng.generator.base.service.MenuBaseService;
import org.springframework.stereotype.Service;

/**
 * 菜单表 服务层实现。
 *
 * @author admin
 * @since 2024-03-06
 */
@Service
public class MenuBaseServiceImpl extends ServiceImpl<MenuMapper, TMenu> implements MenuBaseService {

}
