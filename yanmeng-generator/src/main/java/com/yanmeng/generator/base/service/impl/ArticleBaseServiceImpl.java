package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TArticle;
import com.yanmeng.generator.mapper.ArticleMapper;
import com.yanmeng.generator.base.service.ArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章表 服务层实现。
 *
 * @author admin
 * @since 2024-03-31
 */
@Service
public class ArticleBaseServiceImpl extends ServiceImpl<ArticleMapper, TArticle> implements ArticleBaseService {

}
