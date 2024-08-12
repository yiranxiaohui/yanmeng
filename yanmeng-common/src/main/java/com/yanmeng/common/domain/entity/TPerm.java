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
 * 角色表 实体类。
 *
 * @author admin
 * @since 2024-08-12
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_perm")
public class TPerm implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 权限ID
     */
    @Id(keyType = KeyType.Auto)
    private Integer permId;

    /**
     * 权限名称
     */
    private String permName;

    /**
     * 路径
     */
    private String path;

    /**
     * 权限级别
     */
    private Integer level;

    /**
     * 路径状态（0正常、1停用）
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
