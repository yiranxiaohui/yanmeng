package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户预约记录表 实体类。
 *
 * @author admin
 * @since 2024-07-30
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_user_reservation")
public class TUserReservation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Id(keyType = KeyType.Auto)
    private Integer id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 预约记录ID
     */
    private Integer reservationId;

}
