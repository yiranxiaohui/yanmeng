package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.framework.domain.dto.MenuDTO;
import com.yanmeng.framework.service.AdminService;
import com.yanmeng.generator.base.service.MenuBaseService;
import com.yanmeng.generator.base.service.MenuMetaBaseService;
import com.yanmeng.generator.domain.entity.TMenu;
import com.yanmeng.generator.domain.entity.TMenuMeta;
import com.yanmeng.security.domain.model.LoginUser;
import com.yanmeng.security.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {
    private final HttpServletRequest request;
    private final JwtUtils jwtUtils;
    private final MenuBaseService menuBaseService;
    private final MenuMetaBaseService menuMetaBaseService;

    @Override
    public List<MenuDTO> getMenuList() {
        List<MenuDTO> menus = new ArrayList<>();
        Map<Integer, MenuDTO> relation = new HashMap<>();
        LoginUser loginUser = (LoginUser) request.getAttribute("loginUser");
        Set<String> permissions = loginUser.getPermissions();
        permissions.forEach((s) -> {
            s = s.substring(1);
            String[] split = s.split("/");
            split[0] = "/" + split[0];
            boolean t = true;
            for(String i : split){
                TMenu menu = menuBaseService.getOne(new QueryWrapper().eq("path", i));
                if(menu != null){
                    TMenuMeta meta = menuMetaBaseService.getById(menu.getMetaId());
                    MenuDTO menuDTO = new MenuDTO(menu, meta);
                    if(!ObjectUtils.isEmpty(menu.getFatherId())){
                        MenuDTO father = relation.get(menu.getFatherId());
                        List<MenuDTO> children = father.getChildren();
                        children.add(menuDTO);
                    }
                    if(t && relation.get(menu.getMenuId()) == null){
                        menus.add(menuDTO);
                        t = false;
                    }
                    relation.putIfAbsent(menu.getMenuId(), menuDTO);
                }
            }
        });
        System.out.println("relation = " + relation);

        return menus;
    }
}
