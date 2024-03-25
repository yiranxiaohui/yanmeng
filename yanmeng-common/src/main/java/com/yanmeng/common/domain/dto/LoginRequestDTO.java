package com.yanmeng.common.domain.dto;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@ToString
public class LoginRequestDTO {
    private String username;
    private String password;
    private String captchaCode;
    private String captchaKey;
}
