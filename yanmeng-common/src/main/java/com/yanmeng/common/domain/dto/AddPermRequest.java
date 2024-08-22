package com.yanmeng.common.domain.dto;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Slf4j
public class AddPermRequest {

    private String permName;

    private String path;

    private Integer level;

    private String remark;
}
