package com.yanmeng.common.domain.dto;

import lombok.*;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Reply {
    private Double politics;
    private Double english;
    private Double special_one;
    private Double special_two;
    private Double total;
}
