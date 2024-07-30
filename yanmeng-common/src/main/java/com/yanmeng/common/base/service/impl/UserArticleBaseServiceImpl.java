package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserArticle;
import com.yanmeng.common.base.mapper.UserArticleBaseMapper;
import com.yanmeng.common.base.service.UserArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户文章表 服务层实现。
 *
 * @author admin
 * @since 2024-07-30
 */
@Service
public class UserArticleBaseServiceImpl extends ServiceImpl<UserArticleBaseMapper, TUserArticle> implements UserArticleBaseService {

}
