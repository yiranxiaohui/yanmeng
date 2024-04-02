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
 * 社区标签表 实体类。
 *
 * @author admin
 * @since 2024-04-02
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_community_label")
public class TCommunityLabel implements Serializable {

    /**
     * ID
     */
    @Id(keyType = KeyType.Auto)
    private Integer id;

    /**
     * 社区ID
     */
    private Long communityId;

    /**
     * 标签ID
     */
    private Long labelId;

}
