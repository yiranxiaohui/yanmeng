package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 社区文章表 实体类。
 *
 * @author admin
 * @since 2024-08-19
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_community_article")
public class TCommunityArticle implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 文章ID
     */
    private Long articleId;

}
