package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.Menu;
import com.yanmeng.common.domain.dto.MenuOption;
import com.yanmeng.common.domain.dto.Route;

import java.util.List;

public interface MenuService {
    List<Menu> getMenuList();

    List<Route> getMenuRouteList();

    List<MenuOption> getMenuOptionList();

    Menu getMenuForm(Long id);

    void updateMenu(Menu menu);

    void saveMenu(Menu menu);
}
