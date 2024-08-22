package com.yanmeng.framework.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PredictResult {

    private Double politics;

    private Double english;

    private Double special_one;

    private Double special_two;

    private Double total;
}
