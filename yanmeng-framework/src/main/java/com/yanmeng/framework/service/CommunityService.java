package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.CommunityDTO;
import com.yanmeng.framework.domain.dto.CommunityArticleDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.common.domain.entity.TLabel;

import java.util.List;

/**
 * DATETIME: 2024/1/31 15:59
 * USER: admin
 **/
public interface CommunityService {
    List<CommunityDTO> getCommunityByUserId(Long userId);

    List<TLabel> getLabelListById(Long communityId);

    List<UserArticleDTO> getArticleList(Long communityId, Long labelId);

    TArticle getArticleById(Long articleId);

    void articleEdit(CommunityArticleDTO communityArticleDTO);

    CommunityDTO getCommunityInfoById(Long communityId);

    void saveCommunity(CommunityDTO communityDTO);

    List<CommunityDTO> getAllCommunity();
}
