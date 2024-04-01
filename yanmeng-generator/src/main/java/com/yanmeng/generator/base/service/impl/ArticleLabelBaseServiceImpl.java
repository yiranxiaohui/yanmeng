package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TArticleLabel;
import com.yanmeng.generator.mapper.ArticleLabelMapper;
import com.yanmeng.generator.base.service.ArticleLabelBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章标签表 服务层实现。
 *
 * @author admin
 * @since 2024-03-31
 */
@Service
public class ArticleLabelBaseServiceImpl extends ServiceImpl<ArticleLabelMapper, TArticleLabel> implements ArticleLabelBaseService {

}
