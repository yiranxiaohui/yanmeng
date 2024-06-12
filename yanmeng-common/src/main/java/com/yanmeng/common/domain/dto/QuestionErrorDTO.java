package com.yanmeng.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestionErrorDTO {

    // 问题
    String question;
    // 错误选项
    String wrongOption;
    // 正确选项
    String correctOption;
    

}
