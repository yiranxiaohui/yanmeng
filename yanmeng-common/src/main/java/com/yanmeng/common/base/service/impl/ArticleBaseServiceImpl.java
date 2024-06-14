package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.common.base.mapper.ArticleBaseMapper;
import com.yanmeng.common.base.service.ArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章表 服务层实现。
 *
 * @author admin
 * @since 2024-06-14
 */
@Service
public class ArticleBaseServiceImpl extends ServiceImpl<ArticleBaseMapper, TArticle> implements ArticleBaseService {

}
