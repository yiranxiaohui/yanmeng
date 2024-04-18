package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 学校表 实体类。
 *
 * @author admin
 * @since 2024-04-16
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_school")
public class TSchool implements Serializable {

    /**
     * 学校ID
     */
    @Id
    private Long id;

    /**
     * 学校名
     */
    private String name;

    /**
     * 排序
     */
    private Integer level;

    /**
     * 类型
     */
    private String type;

    /**
     * 首字母
     */
    private String alpha;

}
