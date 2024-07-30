package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TArticleLike;
import com.yanmeng.common.base.mapper.ArticleLikeBaseMapper;
import com.yanmeng.common.base.service.ArticleLikeBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章点赞表 服务层实现。
 *
 * @author admin
 * @since 2024-07-29
 */
@Service
public class ArticleLikeBaseServiceImpl extends ServiceImpl<ArticleLikeBaseMapper, TArticleLike> implements ArticleLikeBaseService {

}
