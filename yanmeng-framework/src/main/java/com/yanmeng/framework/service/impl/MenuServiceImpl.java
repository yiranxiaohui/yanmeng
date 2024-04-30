package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.MenuBaseService;
import com.yanmeng.common.base.service.MenuRoleBaseService;
import com.yanmeng.common.base.service.RoleBaseService;
import com.yanmeng.common.domain.dto.Menu;
import com.yanmeng.common.domain.dto.MenuOption;
import com.yanmeng.common.domain.dto.Route;
import com.yanmeng.common.domain.entity.TMenu;
import com.yanmeng.common.domain.entity.TMenuRole;
import com.yanmeng.common.domain.entity.TRole;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.MenuService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
//            String jsonString = JSON.toJSONString(i);
//            Menu menu = JSON.parseObject(jsonString, Menu.class);
            Menu menu = toMenu(i);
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
                Route route = toRoute(i);
                routeMap.put(i.getId(), route);
                List<Long> roleIdList = menuRoleBaseService.list(new QueryWrapper().eq("menu_id", i.getId())).stream().map(TMenuRole::getRoleId).toList();
                if(!CollectionUtils.isEmpty(roleIdList)){
                    List<TRole> roleList = roleBaseService.listByIds(roleIdList);
                    route.getMeta().getRoles().addAll(roleList.stream().map(TRole::getCode).toList());
                    Route parent = routeMap.get(i.getParentId());
                    if(!ObjectUtils.isEmpty(parent)) parent.getChildren().add(route);
                }
            });
        }
        routeMap.forEach((k, v) -> {
            if(root.contains(k)) routeList.add(v);
        });
        return routeList;
    }

    @Override
    public List<MenuOption> getMenuOptionList() {
        List<TMenu> tMenuList = menuBaseService.list();
//        System.out.println("tMenuList = " + tMenuList);
        Map<Long, MenuOption> menuMap = new HashMap<>();
        List<MenuOption> menuOptionList = toMenuOptionList(tMenuList);
        List<MenuOption> rootList = new ArrayList<>();
        if(CollectionUtils.isEmpty(menuOptionList)) return null;
        menuOptionList.forEach(i -> {
            if(i.getParentId() == 0) rootList.add(i);
            menuMap.put(i.getId(), i);
        });
        menuOptionList.forEach(i -> {
            if(i.getParentId() != 0){
                List<MenuOption> menu = menuMap.get(i.getParentId()).getChildren();
                menu.add(i);
            }
        });
        return rootList;
    }

    @Override
    public Menu getMenuForm(Long id) {
        TMenu tMenu = menuBaseService.getById(id);
        return toMenu(tMenu);
    }

    @Override
    @Transactional
    public void updateMenu(Menu menu) {
        TMenu tMenu = toTMenu(menu);
        boolean update = menuBaseService.updateById(tMenu);
        if(!update) throw new RuntimeException();
    }

    @Override
    @Transactional
    public void saveMenu(Menu menu) {
        TMenu tMenu = toTMenu(menu);
        tMenu.setId(SnowflakeUtils.createId());
        boolean update = false;
        boolean name = menuBaseService.exists(new QueryWrapper().eq("name", menu.getName()));
        if(!name){
            update = menuBaseService.save(tMenu);
        }
        System.out.println("update = " + update);
        if(!update) throw new RuntimeException();
    }

    public List<MenuOption> toMenuOptionList(List<TMenu> tMenuList){
        if(CollectionUtils.isEmpty(tMenuList)) return null;
        List<MenuOption> menuOptionList = new ArrayList<>();
        tMenuList.forEach(i -> menuOptionList.add(toMenuOption(i)));
        return menuOptionList;
    }

    public MenuOption toMenuOption(TMenu tMenu){
        return MenuOption.builder()
                .id(tMenu.getId())
                .parentId(tMenu.getParentId())
                .label(tMenu.getName())
                .value(tMenu.getId().toString())
                .children(new ArrayList<>())
                .build();
    }

    public Route toRoute(TMenu tMenu){
        return Route.builder()
                .path(tMenu.getPath())
                .component(tMenu.getComponent())
                .redirect(tMenu.getRedirect())
                .name(tMenu.getName())
                .meta(Route.Meta.builder().title(tMenu.getName()).icon(tMenu.getIcon()).hidden(!tMenu.getVisible()).roles(new ArrayList<>()).build())
                .children(new ArrayList<>())
                .build();
    }

    public List<Menu> toMenuList(List<TMenu> tMenuList){
        if(CollectionUtils.isEmpty(tMenuList)) return null;
        List<Menu> menuList = new ArrayList<>();
        tMenuList.forEach(i -> menuList.add(toMenu(i)));
        return menuList;
    }

    public Menu toMenu(TMenu tMenu){
        return Menu.builder()
                .id(tMenu.getId())
                .parentId(tMenu.getParentId())
                .name(tMenu.getName())
                .type(tMenu.getType())
                .path(tMenu.getPath())
                .component(tMenu.getComponent())
                .sort(tMenu.getSort())
                .visible(tMenu.getVisible())
                .icon(tMenu.getIcon())
                .redirect(tMenu.getRedirect())
                .perm(tMenu.getPerm())
                .build();
    }

    public TMenu toTMenu(Menu menu){
        return TMenu.builder()
                .id(menu.getId())
                .name(menu.getName())
                .parentId(menu.getParentId())
                .component(menu.getComponent())
                .type(menu.getType())
                .path(menu.getPath())
                .visible(menu.getVisible())
                .sort(menu.getSort())
                .icon(menu.getIcon())
                .redirect(menu.getRedirect())
                .build();
    }
}
