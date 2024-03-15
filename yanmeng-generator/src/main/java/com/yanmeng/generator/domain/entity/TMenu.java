package com.yanmeng.generator.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 菜单表 实体类。
 *
 * @author admin
 * @since 2024-03-06
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_menu")
public class TMenu implements Serializable {

    /**
     * 菜单ID
     */
    @Id(keyType = KeyType.Auto)
    private Integer menuId;

    /**
     * 路径
     */
    private String path;

    /**
     * 视图路径
     */
    private String component;

    /**
     * 重定向
     */
    private String redirect;

    /**
     * 菜单名
     */
    private String name;

    /**
     * 元数据ID
     */
    private Integer metaId;

    /**
     * 父菜单ID
     */
    private Integer fatherId;

}
