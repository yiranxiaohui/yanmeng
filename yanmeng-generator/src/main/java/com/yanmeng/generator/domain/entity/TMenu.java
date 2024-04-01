package com.yanmeng.generator.domain.entity;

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
 * @since 2024-03-31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_menu")
public class TMenu implements Serializable {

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
     * 图标
     */
    private String icon;

    /**
     * 路由名称
     */
    private String routeName;

    /**
     * 路由相对路径
     */
    private String routePath;

    /**
     * 组件路径
     */
    private String component;

    /**
     * 菜单级别
     */
    private Integer level;

    /**
     * 菜单次序
     */
    private Integer sort;

    /**
     * 菜单是否可见（1：显示，0：隐藏）
     */
    private Integer visible;

    /**
     * 跳转路径
     */
    private String redirect;

    /**
     * 菜单类型(1:菜单 2:目录 3:外链 4:按钮)
     */
    private String type;

    /**
     * 按钮权限标识
     */
    private String perm;

}
