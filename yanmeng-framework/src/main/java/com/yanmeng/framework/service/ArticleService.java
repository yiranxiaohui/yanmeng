package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;

public interface ArticleService {
    void like(Long articleId);

    Integer getLikeNum(Long articleId);

    UserDTO getUserDTO(Long articleId);

    UserArticleDTO getInfo(Long articleId);

    void getRecommendList();
}
