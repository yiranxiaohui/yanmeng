package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.CommunityArticleBO;
import com.yanmeng.generator.mapper.CommunityArticleMapper;
import com.yanmeng.generator.base.service.CommunityArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区文章表 服务层实现。
 *
 * @author admin
 * @since 2024-02-01
 */
@Service
public class CommunityArticleBaseServiceImpl extends ServiceImpl<CommunityArticleMapper, CommunityArticleBO> implements CommunityArticleBaseService {

}
