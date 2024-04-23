package com.yanmeng.common.domain.dto;

import lombok.Data;

@Data
public class QuestionErrorDTO {

    // 问题
    String question;
    // 错误选项
    String wrongOption;
    // 正确选项
    String correctOption;

}
