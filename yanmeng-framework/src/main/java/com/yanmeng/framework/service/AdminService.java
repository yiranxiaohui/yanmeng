package com.yanmeng.framework.service;

import com.yanmeng.framework.domain.dto.MenuDTO;

import java.util.List;

public interface AdminService {
    List<MenuDTO> getMenuList();
}
