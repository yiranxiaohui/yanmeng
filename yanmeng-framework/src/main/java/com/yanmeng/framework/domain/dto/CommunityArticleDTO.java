package com.yanmeng.framework.domain.dto;

import com.alibaba.fastjson.serializer.ToStringSerializer;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.common.domain.entity.TCommunity;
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
    @JsonSerialize(as = ToStringSerializer.class)
    private Long communityId;
    @JsonSerialize(as = ToStringSerializer.class)
    private Long labelId;
    private TArticle article;
}
