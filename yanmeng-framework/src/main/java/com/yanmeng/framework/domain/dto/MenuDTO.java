package com.yanmeng.framework.domain.dto;

import com.yanmeng.generator.domain.entity.TMenu;
import com.yanmeng.generator.domain.entity.TMenuMeta;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MenuDTO {
    private String path;
    private String component;
    private String redirect;
    private String name;
    private Meta meta;
    private List<MenuDTO> children = new ArrayList<>();

    public MenuDTO(TMenu menu, TMenuMeta meta) {
        this.path = menu.getPath();
        this.component = menu.getComponent();
        this.redirect = menu.getRedirect();
        this.name = menu.getName();
        this.meta = new Meta(meta);
    }
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class Meta {
    private boolean hidden;
    private boolean alwaysShow;
    private String title;
    private String icon;
    private boolean noCache;
    private boolean breadcrumb;
    private boolean affix;
    private boolean noTagsView;
    private String activeMenu;
    private boolean canTo;
    private Set<String> permission;

    public Meta(TMenuMeta meta){
        this.hidden = meta.getHidden();
        this.alwaysShow = meta.getAlwaysShow();
        this.title = meta.getTitle();
        this.icon = meta.getIcon();
        this.noCache = meta.getNoCache();
        this.breadcrumb = meta.getBreadcrumb();
        this.affix = meta.getAffix();
        this.noTagsView = meta.getNoTagsView();
        this.activeMenu = meta.getActiveMenu();
        this.canTo = meta.getCanTo();
    }
}
