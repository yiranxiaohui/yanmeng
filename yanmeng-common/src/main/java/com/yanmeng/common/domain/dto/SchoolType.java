package com.yanmeng.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SchoolType {
    private String name;
    private Boolean is985;
    private Boolean is211;
    private Boolean isGood;
}
