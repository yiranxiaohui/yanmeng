package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TArticleLabel;
import com.yanmeng.common.base.mapper.ArticleLabelBaseMapper;
import com.yanmeng.common.base.service.ArticleLabelBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章标签表 服务层实现。
 *
 * @author admin
 * @since 2024-07-31
 */
@Service
public class ArticleLabelBaseServiceImpl extends ServiceImpl<ArticleLabelBaseMapper, TArticleLabel> implements ArticleLabelBaseService {

}
