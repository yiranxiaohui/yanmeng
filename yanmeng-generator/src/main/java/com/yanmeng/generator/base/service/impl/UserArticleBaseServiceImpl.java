package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TUserArticle;
import com.yanmeng.generator.mapper.UserArticleMapper;
import com.yanmeng.generator.base.service.UserArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户文章表 服务层实现。
 *
 * @author admin
 * @since 2024-03-31
 */
@Service
public class UserArticleBaseServiceImpl extends ServiceImpl<UserArticleMapper, TUserArticle> implements UserArticleBaseService {

}
