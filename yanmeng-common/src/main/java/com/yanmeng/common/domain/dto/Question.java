package com.yanmeng.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Question implements Serializable {

    /**
     * 题目ID
     */
    private Long id;

    /**
     * 题目内容
     */
    private String content;

    private List<Option> optionList;

    @Data
    @Builder
    public static class Option {
        /**
         * 选项内容
         */
        private String content;

        /**
         * 是否为正确答案
         */
        private Boolean isCorrect;
    }
}

