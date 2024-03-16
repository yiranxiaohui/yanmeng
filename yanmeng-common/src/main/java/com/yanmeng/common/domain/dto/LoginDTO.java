package com.yanmeng.common.domain.dto;

import lombok.*;

import java.util.Set;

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
    private String token;
    private Set<String> role;
    private Set<String> permissions;
}
