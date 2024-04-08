package com.yanmeng.common.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "角色下拉数据源")
public class RoleOption {
    private Long value;
    private String label;
}
