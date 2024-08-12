package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.framework.domain.dto.ArticleReviewDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;

import java.util.List;

public interface ArticleService {
    void like(Long articleId);
    void like(Long articleId, Long userId);

    Integer getLikeNum(Long articleId);

    UserDTO getUserDTOByArticleId(Long articleId);

    UserArticleDTO getInfo(Long articleId);

    List<UserArticleDTO> getRecommendList();

    List<UserArticleDTO> getUserArticleDTOList(List<TArticle> tArticleList);

    List<ArticleReviewDTO> getArticleReviewList(Long articleId);

    void publishArticleReview(ArticleReviewDTO articleReviewDTO);

    List<ArticleDTO> getArticleList();
}
