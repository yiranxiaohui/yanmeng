package com.yanmeng.common.entity.dto;

import lombok.*;

/**
 * DATETIME: 2023/12/23 16:43
 * USER: admin
 **/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LoginDTO {
    private String username;
    private String password;
}
