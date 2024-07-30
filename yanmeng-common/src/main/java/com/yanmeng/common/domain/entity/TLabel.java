package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 标签表 实体类。
 *
 * @author admin
 * @since 2024-07-29
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_label")
public class TLabel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 标签ID
     */
    @Id
    private Long id;

    /**
     * 标签类型
     */
    private String type;

    /**
     * 是否默认有
     */
    private Boolean isDefault;

    /**
     * 标签名
     */
    private String name;

}
