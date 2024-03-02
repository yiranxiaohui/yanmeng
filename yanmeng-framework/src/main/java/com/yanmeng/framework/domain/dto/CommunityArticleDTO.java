package com.yanmeng.framework.domain.dto;

import com.yanmeng.generator.domain.entity.TArticle;
import com.yanmeng.generator.domain.entity.TCommunity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DATETIME: 2024/2/18 12:53
 * USER: admin
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommunityArticleDTO {
    private TCommunity community;
    private TArticle article;
}
