package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.sql.Time;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 自习室表 实体类。
 *
 * @author admin
 * @since 2024-08-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_study_room")
public class TStudyRoom implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 自习室ID
     */
    @Id(keyType = KeyType.Auto)
    private Integer stId;

    /**
     * 建筑物名称
     */
    private String building;

    /**
     * 楼层信息
     */
    private String floor;

    /**
     * 房间号码
     */
    private String roomNum;

    /**
     * 房间
     */
    private String purpose;

    /**
     * 开放时间
     */
    private Time openTime;

    /**
     * 关闭时间
     */
    private Time closeTime;

    /**
     * 座位总数
     */
    private Integer seatTotal;

}
