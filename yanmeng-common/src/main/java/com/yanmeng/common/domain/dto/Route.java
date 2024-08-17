package com.yanmeng.common.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@Schema(description = "路由对象")
public class Route {


    @Schema(description = "路由路径")
    private String path;

    @Schema(description = "组件路径")
    private String component;

    @Schema(description = "跳转链接")
    private String redirect;

    @Schema(description = "路由名称")
    private String name;

    @Schema(description = "路由属性")
    private Meta meta;

    @Schema(description = "子路由")
    private List<Route> children;

    @Data
    @Builder
    @Schema(description = "路由属性")
    public static class Meta {

        @Schema(description = "路由标题")
        private String title;

        @Schema(description = "路由图标")
        private String icon;

        @Schema(description = "是否隐藏（true：是，false：否）")
        private Boolean hidden;

        @Schema(description = "路由所需要的角色列表")
        private List<String> roles;

        @Schema(description = "【菜单】是否开启页面缓存")
        private Boolean keepAlive;

        @Schema(description = "【目录】只有一个子路由是否始终显示")
        private Boolean allowsShow;
    }
}
