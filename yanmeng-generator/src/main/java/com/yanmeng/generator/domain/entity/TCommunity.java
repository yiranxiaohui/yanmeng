package com.yanmeng.generator.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 社区表 实体类。
 *
 * @author admin
 * @since 2024-02-14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_community")
public class TCommunity implements Serializable {

    /**
     * 社区ID
     */
    @Id
    private Long communityId;

    /**
     * 社区名
     */
    private String name;

    /**
     * 社区图片地址
     */
    private String image;

    /**
     * 删除标志（0存在、1删除）
     */
    private String delFlag;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 创建者ID
     */
    private Long createBy;

    /**
     * 备注
     */
    private String remark;

}
