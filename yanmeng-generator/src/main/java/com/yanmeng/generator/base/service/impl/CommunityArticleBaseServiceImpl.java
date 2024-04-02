package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TCommunityArticle;
import com.yanmeng.generator.mapper.CommunityArticleMapper;
import com.yanmeng.generator.base.service.CommunityArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区文章表 服务层实现。
 *
 * @author admin
 * @since 2024-04-02
 */
@Service
public class CommunityArticleBaseServiceImpl extends ServiceImpl<CommunityArticleMapper, TCommunityArticle> implements CommunityArticleBaseService {

}
