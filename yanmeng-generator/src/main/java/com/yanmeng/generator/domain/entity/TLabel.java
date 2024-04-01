package com.yanmeng.generator.domain.entity;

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
 * @since 2024-03-31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_label")
public class TLabel implements Serializable {

    /**
     * 标签ID
     */
    @Id
    private Long labelId;

    /**
     * 标签名
     */
    private String name;

}
