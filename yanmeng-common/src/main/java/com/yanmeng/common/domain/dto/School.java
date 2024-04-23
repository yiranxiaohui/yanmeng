package com.yanmeng.common.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.mybatisflex.annotation.Column;
import com.yanmeng.common.domain.entity.TSchool;
import com.yanmeng.common.domain.entity.TUser;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class School implements Serializable {

    /**
     * 学校ID
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 学校名
     */
    private String name;

    /**
     * 排序
     */
    private Integer level;

    /**
     * 类型
     */
    private String type;

    /**
     * 首字母
     */
    private String alpha;

    /**
     * 学校校徽
     */
    private String badgeUrl;

    /**
     * 学校所在地
     */
    private String province;

    /**
     * 是否是985
     */
    private Boolean is985;

    /**
     * 是否是211
     */
    private Boolean is211;

    /**
     * 是否是双一流
     */
    private Boolean isGood;

    /**
     * 介绍
     */
    private String introduction;

    /**
     * 奖学金
     */
    private String scholarship;

    public School(TSchool tSchool){
        this.id = tSchool.getId();
        this.name = tSchool.getName();
        this.alpha = tSchool.getAlpha();
    }
}
