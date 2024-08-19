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
 * 课程 实体类。
 *
 * @author admin
 * @since 2024-08-19
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_course")
public class TCourse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 课程名
     */
    private String name;

    /**
     * 课程描述
     */
    private String description;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 封面
     */
    private String imgUrl;

}
