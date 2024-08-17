package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TArticleReview;
import com.yanmeng.common.base.mapper.ArticleReviewBaseMapper;
import com.yanmeng.common.base.service.ArticleReviewBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章评论表 服务层实现。
 *
 * @author admin
 * @since 2024-08-17
 */
@Service
public class ArticleReviewBaseServiceImpl extends ServiceImpl<ArticleReviewBaseMapper, TArticleReview> implements ArticleReviewBaseService {

}
