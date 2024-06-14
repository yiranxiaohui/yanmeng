package com.yanmeng.framework.service;

public interface ArticleService {
    void like(Long articleId);

    Integer getLikeNum(Long articleId);
}
