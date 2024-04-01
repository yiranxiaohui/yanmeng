package com.yanmeng.common.domain.dto;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Slf4j
public class RegisterRequest {

    private String username;

    private String password;

    private String nickname;

    private String sex;

    private String phone;

    private Captcha captcha;

}
