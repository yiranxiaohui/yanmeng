package com.yanmeng.common.domain.dto;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Slf4j
public class UpdateCourseRequest {

    private Long id;

    private String name;

    private String cover;

    private String description;

}
