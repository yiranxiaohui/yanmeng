package com.yanmeng.common.domain.dto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1;

    private Long userId;

    private String nickname;

    private String avatar;

    private Set<String> roles;

    private Set<String> permissions;
}
