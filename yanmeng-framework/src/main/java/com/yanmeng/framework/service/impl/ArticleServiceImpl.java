package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.ArticleBaseService;
import com.yanmeng.common.base.service.ArticleLikeBaseService;
import com.yanmeng.common.domain.entity.TArticleLike;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.ArticleService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {
    private final ArticleBaseService articleBaseService;
    private final ArticleLikeBaseService articleLikeBaseService;
    private final HttpServletRequest request;

    /**
     * 点赞
     * @param articleId 文章ID
     */
    @Override
    @Transactional
    public void like(Long articleId) {
        Long userId = (Long) request.getAttribute("userId");
        articleLikeBaseService.save(TArticleLike.builder()
                        .liker(userId)
                        .articleId(articleId)
                        .id(SnowflakeUtils.createId())
                .build());
    }

    @Override
    public Integer getLikeNum(Long articleId) {
        long count = articleLikeBaseService.count(new QueryWrapper().eq("article_id", articleId));
        return Math.toIntExact(count);
    }
}
