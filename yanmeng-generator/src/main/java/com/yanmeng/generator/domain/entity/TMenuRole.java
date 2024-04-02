package com.yanmeng.generator.domain.entity;

import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 菜单角色表 实体类。
 *
 * @author admin
 * @since 2024-04-02
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_menu_role")
public class TMenuRole implements Serializable {

    /**
     * 菜单ID
     */
    private Long menuId;

    /**
     * 角色ID
     */
    private Long roleId;

}
