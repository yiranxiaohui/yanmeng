package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 学校表 实体类。
 *
 * @author admin
 * @since 2024-07-29
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_school")
public class TSchool implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 学校ID
     */
    @Id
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
     * 所在地
     */
    private String province;

    /**
     * 校徽路径
     */
    private String badgeUrl;

    /**
     * 是否是985
     */
    @Column("is_985")
    private Boolean is985;

    /**
     * 是否是211
     */
    @Column("is_211")
    private Boolean is211;

    /**
     * 是否是双一流
     */
    private Boolean isGood;

    /**
     * 是否是考研院校
     */
    private Boolean isGraduateSchool;

    /**
     * 介绍
     */
    private String introduction;

    /**
     * 奖学金
     */
    private String scholarship;

}
