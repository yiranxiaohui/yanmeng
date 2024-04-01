package com.yanmeng.common.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
@ToString
@Slf4j
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "菜单")
public class Menu implements Serializable {

    @Serial
    private final static long serialVersionUID = 1;

    @Schema(description = "菜单ID")
    private Integer id;

    @Schema(description = "父菜单ID")
    private Integer parentId;

    @Schema(description = "菜单名称")
    private String name;

    @Schema(description = "图标")
    private String icon;

    @Schema(description = "路由名称")
    private String routeName;

    @Schema(description = "组件路径")
    private String component;

    @Schema(description = "菜单排序")
    private Integer sort;

    @Schema(description = "菜单是否可见（1：显示，0：隐藏）")
    private Integer visible;

    @Schema(description = "跳转路径")
    private String redirect;

    @Schema(description = "菜单类型")
    private String type;

    @Schema(description = "按钮权限")
    private String perm;

    @Schema(description = "子菜单")
    private List<Menu> children;
}
