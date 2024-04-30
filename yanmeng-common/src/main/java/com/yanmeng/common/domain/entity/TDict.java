package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 字典表 实体类。
 *
 * @author admin
 * @since 2024-04-30
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_dict")
public class TDict implements Serializable {

    /**
     * 字典ID
     */
    @Id
    private Long id;

    /**
     * 字典名
     */
    private String label;

    /**
     * 字典值
     */
    private String value;

}
