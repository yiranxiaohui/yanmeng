package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TMenuMeta;
import com.yanmeng.generator.mapper.MenuMetaMapper;
import com.yanmeng.generator.base.service.MenuMetaBaseService;
import org.springframework.stereotype.Service;

/**
 * 菜单元数据表 服务层实现。
 *
 * @author admin
 * @since 2024-03-06
 */
@Service
public class MenuMetaBaseServiceImpl extends ServiceImpl<MenuMetaMapper, TMenuMeta> implements MenuMetaBaseService {

}
