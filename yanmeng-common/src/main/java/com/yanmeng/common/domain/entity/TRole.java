package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 角色表 实体类。
 *
 * @author admin
 * @since 2024-07-29
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_role")
public class TRole implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    @Id
    private Long id;

    /**
     * 角色名称
     */
    private String name;

    /**
     * 角色编码
     */
    private String code;

    /**
     * 角色状态（0正常、1停用）
     */
    private String status;

    /**
     * 删除标志（0存在、1删除）
     */
    private String delFlag;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 创建者ID
     */
    private Long createBy;

    /**
     * 备注
     */
    private String remark;

}
