package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.CommunityDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.common.domain.entity.TCommunity;
import com.yanmeng.common.domain.entity.TLabel;

import java.util.List;

/**
 * DATETIME: 2024/1/31 15:59
 * USER: admin
 **/
public interface CommunityService {
    List<CommunityDTO> getCommunityByUserId(Long userId);

    List<TLabel> getLabelListById(Long communityId);

    List<UserArticleDTO> getArticleListByLabelId(Long labelId);

    TArticle getArticleById(Long articleId);

    boolean articleEdit(TCommunity community, TArticle article);

    CommunityDTO getCommunityInfoById(Long communityId);

    void saveCommunity(CommunityDTO communityDTO);
}
