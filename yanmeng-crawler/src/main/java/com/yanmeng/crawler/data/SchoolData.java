package com.yanmeng.crawler.data;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@Data
@AllArgsConstructor
@Builder
public class SchoolData {
    private Integer year;
    private String degreeTypeName;
    private String specialCode;
    private String specialName;
    private Integer total;
    private Integer politics;
    private Integer english;
    private Integer specialOne;
    private Integer specialTwo;
    private String schoolName;
    private Integer schoolId;
    private String provinceName;
    private String typeName;
    private Integer is985;
    private Integer is211;
    private String provinceArea;
    private String imageUrl;
    private List<String> schoolSite;
    private List<String> schoolPhone;
    private List<String> schoolEmail;
    private String intro;
    private String worldRank;
    private String comprehensiveRank;
}
