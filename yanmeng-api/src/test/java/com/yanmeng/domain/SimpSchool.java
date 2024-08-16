package com.yanmeng.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SimpSchool {
    private Integer code;
    private String msg;
    private List<DataDTO> data;

    @NoArgsConstructor
    @Data
    public static class DataDTO {
        private String uuid;
        private String code;
        private String name;
        private Integer level;
        private String get_level_display;
        private String alpha;
    }
}
