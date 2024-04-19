package com.yanmeng.domain;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class School {

    private Integer code;
    private String msg;
    private DataDTO data;

    @NoArgsConstructor
    @Data
    public static class DataDTO {
        private Integer count;
        private String next;
        private Object previous;
        private List<ResultsDTO> results;

        @NoArgsConstructor
        @Data
        public static class ResultsDTO {
            private String code;
            private String name;
            private String province;
            private String badge_url;
            private List<String> level;
        }
    }
}