package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 菜单表 实体类。
 *
 * @author admin
 * @since 2024-07-31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_menu")
public class TMenu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 菜单ID
     */
    @Id
    private Long id;

    /**
     * 父菜单ID
     */
    private Long parentId;

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 菜单类型
     */
    private String type;

    /**
     * 菜单路径
     */
    private String path;

    /**
     * 组件路径
     */
    private String component;

    /**
     * 菜单次序
     */
    private Integer sort;

    /**
     * 菜单是否显示
     */
    private Boolean hidden;

    /**
     * 图标
     */
    private String icon;

    /**
     * 跳转路径
     */
    private String redirect;

    /**
     * 按钮权限标识
     */
    private String perm;

}
