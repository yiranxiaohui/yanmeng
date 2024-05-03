package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.Menu;
import com.yanmeng.common.domain.dto.Route;

import java.util.List;

public interface MenuService {
    List<Menu> getMenuList();

    List<Route> getMenuRouteList();


}
