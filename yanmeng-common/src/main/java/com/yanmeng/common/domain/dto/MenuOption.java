package com.yanmeng.common.domain.dto;

import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Data
@Builder
@Slf4j
@AllArgsConstructor
@NoArgsConstructor
public class MenuOption {
    /**
     * 菜单ID
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 菜单名
     */
    private String label;

    /**
     * 值
     */
    private String value;

    /**
     * 子菜单
     */
    private List<MenuOption> children;

    /**
     * 父菜单
     */
    @JSONField(serialize = false)
    @JsonIgnore
    private Long parentId;

}
