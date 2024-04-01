package com.yanmeng.framework.service.impl;

import com.yanmeng.common.domain.dto.Menu;
import com.yanmeng.framework.service.MenuService;
import com.yanmeng.generator.base.service.MenuBaseService;
import com.yanmeng.generator.domain.entity.TMenu;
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

    @Override
    @Transactional
    public List<Menu> getMenuList() {
        List<TMenu> list = menuBaseService.list();
        log.info(list);
        // 筛选出根目录列表
        list.sort(Comparator.comparingInt(TMenu::getLevel));
        List<TMenu> rootList = new ArrayList<>();
        Map<Long, TMenu> rootMap = new HashMap<>();
        int maxLevel = list.get(list.size() - 1).getLevel();
        for(int i = 0, index = 0; i <= maxLevel; i++){
            TMenu tMenu = list.get(index);
            if(tMenu.getLevel() == 0){
                rootList.add(tMenu);
                rootMap.put(tMenu.getId(), tMenu);
            }else{
                TMenu root = rootMap.get(tMenu.getParentId());
//                root.
            }
        }
        return null;
    }
}
