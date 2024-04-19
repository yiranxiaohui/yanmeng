package com.yanmeng.common.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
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
    @JsonSerialize(using = ToStringSerializer.class)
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
         * 选项ID
         */
        @JsonSerialize(using = ToStringSerializer.class)
        private Long id;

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

