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
 * 学校专业 实体类。
 *
 * @author admin
 * @since 2024-08-17
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_school_major")
public class TSchoolMajor implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 专业id
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 学校id
     */
    private Long schoolId;

    /**
     * 专业名
     */
    private String majorName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

}
