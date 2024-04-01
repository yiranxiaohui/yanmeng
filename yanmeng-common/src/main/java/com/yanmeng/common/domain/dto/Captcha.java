package com.yanmeng.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Captcha {
    private String captchaKey;
    private String captchaCode;
    private String captchaBase64;
}
