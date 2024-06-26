package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 题单表 实体类。
 *
 * @author admin
 * @since 2024-06-26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_subject")
public class TSubject implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 题单ID
     */
    @Id
    private Long id;

    /**
     * 题单名
     */
    private String name;

    /**
     * 级别
     */
    private Integer level;

    /**
     * 父题单ID
     */
    private Long parentId;

    /**
     * 图片
     */
    private String picture;

}
