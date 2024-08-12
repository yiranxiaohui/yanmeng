package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 预约记录表 实体类。
 *
 * @author admin
 * @since 2024-08-12
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_reservation_log")
public class TReservationLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Id(keyType = KeyType.Auto)
    private Integer reId;

    /**
     * 座位ID
     */
    private Integer seatId;

    /**
     * 位置
     */
    private String location;

    /**
     * 预约时间
     */
    private LocalDateTime time;

    /**
     * 是否使用(1：使用，0：未使用，-1：已取消)
     */
    private String isUsed;

}
