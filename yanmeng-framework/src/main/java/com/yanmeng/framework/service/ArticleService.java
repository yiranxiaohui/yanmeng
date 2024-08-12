package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.framework.domain.dto.UserArticleDTO;

import java.util.List;

public interface ArticleService {
    void like(Long articleId);

    Integer getLikeNum(Long articleId);

    UserDTO getUserDTO(Long articleId);

    UserArticleDTO getInfo(Long articleId);

    List<UserArticleDTO> getRecommendList();

    List<UserArticleDTO> getUserArticleDTOList(List<TArticle> tArticleList);
}
