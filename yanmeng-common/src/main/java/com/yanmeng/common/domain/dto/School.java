package com.yanmeng.common.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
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

    public School(TSchool tSchool){
        this.id = tSchool.getId();
        this.name = tSchool.getName();
        this.alpha = tSchool.getAlpha();
    }
}
