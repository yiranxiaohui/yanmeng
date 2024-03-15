package com.yanmeng.generator.domain.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 菜单元数据表 实体类。
 *
 * @author admin
 * @since 2024-03-06
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_menu_meta")
public class TMenuMeta implements Serializable {

    /**
     * 元数据ID
     */
    @Id(keyType = KeyType.Auto)
    private Integer metaId;

    /**
     * 是否在侧边栏隐藏
     */
    private Boolean hidden;

    /**
     * 是否一直显示在根菜单
     */
    private Boolean alwaysShow;

    /**
     * 侧边栏名字
     */
    private String title;

    /**
     * 菜单图标
     */
    private String icon;

    /**
     * 是否不缓存
     */
    private Boolean noCache;

    /**
     * 是否在breadcrumb面包屑中显示
     */
    private Boolean breadcrumb;

    /**
     * 是否一直固定在tag项中
     */
    private Boolean affix;

    /**
     * 是否不会出现在tag中
     */
    private Boolean noTagsView;

    /**
     * 高亮菜单路径
     */
    @Column(value = "activeMenu")
    private String activeMenu;

    /**
     * 是否可以跳转
     */
    private Boolean canTo;

}
