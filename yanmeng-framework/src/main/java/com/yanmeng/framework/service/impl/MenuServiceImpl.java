package com.yanmeng.framework.service.impl;

import com.alibaba.fastjson2.JSON;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.MenuBaseService;
import com.yanmeng.common.base.service.MenuRoleBaseService;
import com.yanmeng.common.base.service.RoleBaseService;
import com.yanmeng.common.domain.dto.Menu;
import com.yanmeng.common.domain.dto.Route;
import com.yanmeng.common.domain.entity.TMenu;
import com.yanmeng.common.domain.entity.TMenuRole;
import com.yanmeng.common.domain.entity.TRole;
import com.yanmeng.framework.service.MenuService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Log4j2
public class MenuServiceImpl implements MenuService {

    private final MenuBaseService menuBaseService;
    private final MenuRoleBaseService menuRoleBaseService;
    private final RoleBaseService roleBaseService;

    @Override
    public List<Menu> getMenuList() {
        List<TMenu> list = menuBaseService.list();
//        log.info(list);
        // 筛选出根目录列表
        Set<Long> root = list.stream().filter(i -> !ObjectUtils.isEmpty(i.getParentId()) && i.getParentId() == 0).map(TMenu::getId).collect(Collectors.toSet());
        Map<Long, Menu> menuMap = new HashMap<>();
        list.forEach(i -> {
            String jsonString = JSON.toJSONString(i);
            Menu menu = JSON.parseObject(jsonString, Menu.class);
            menuMap.put(menu.getId(), menu);
            if(!ObjectUtils.isEmpty(menu.getParentId())){
                Menu parent = menuMap.get(menu.getParentId());
                if(!ObjectUtils.isEmpty(parent)){
                    if(ObjectUtils.isEmpty(parent.getChildren())) parent.setChildren(new ArrayList<>());
                    parent.getChildren().add(menu);
                }
            }
        });
        List<Menu> menuList = new ArrayList<>();
        menuMap.forEach((k, v) -> {
            if(root.contains(k)) menuList.add(v);
        });
        return menuList;
    }

    @Override
    public List<Route> getMenuRouteList() {
        List<Route> routeList = new ArrayList<>();
        Map<Long, Route> routeMap = new HashMap<>();
        List<TMenu> menuList = menuBaseService.list().stream().sorted(Comparator.comparing(TMenu::getId).thenComparing(TMenu::getSort)).toList();
        Set<Long> root = new HashSet<>();
        if(!CollectionUtils.isEmpty(menuList)){
            menuList.forEach(i -> {
                if(i.getParentId() == 0) root.add(i.getId());
                Route route = Route.builder()
                        .path(i.getPath())
                        .component(i.getComponent())
                        .redirect(i.getRedirect())
                        .name(i.getName())
                        .meta(Route.Meta.builder().title(i.getName()).icon(i.getIcon()).hidden(i.getHidden()).roles(new ArrayList<>()).build())
                        .children(new ArrayList<>())
                        .build();
                routeMap.put(i.getId(), route);
                List<Long> roleIdList = menuRoleBaseService.list(new QueryWrapper().eq("menu_id", i.getId())).stream().map(TMenuRole::getRoleId).toList();
                if(!CollectionUtils.isEmpty(roleIdList)){//增加程序健壮性，防止角色为空
                    List<TRole> roleList = roleBaseService.listByIds(roleIdList);
                    route.getMeta().getRoles().addAll(roleList.stream().map(TRole::getCode).toList());
                    Route parent = routeMap.get(i.getParentId());
                    if(!ObjectUtils.isEmpty(parent)) parent.getChildren().add(route);
                }else{
                    log.warn("菜单[{}]未配置角色", i.getName());
                }

            });
        }
        routeMap.forEach((k, v) -> {
            if(root.contains(k)) routeList.add(v);
        });
        return routeList;
    }
}
