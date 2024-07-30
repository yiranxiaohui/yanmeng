package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TMenu;
import com.yanmeng.common.base.mapper.MenuBaseMapper;
import com.yanmeng.common.base.service.MenuBaseService;
import org.springframework.stereotype.Service;

/**
 * 菜单表 服务层实现。
 *
 * @author admin
 * @since 2024-07-29
 */
@Service
public class MenuBaseServiceImpl extends ServiceImpl<MenuBaseMapper, TMenu> implements MenuBaseService {

}
