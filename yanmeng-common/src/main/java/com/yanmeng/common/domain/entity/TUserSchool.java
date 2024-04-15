package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户学校表 实体类。
 *
 * @author admin
 * @since 2024-04-15
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_user_school")
public class TUserSchool implements Serializable {

    /**
     * 用户ID
     */
    @Id
    private Long userId;

    /**
     * 学校ID
     */
    private Long schoolId;

}
