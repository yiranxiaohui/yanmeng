package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.UserArticleBO;
import com.yanmeng.generator.mapper.UserArticleMapper;
import com.yanmeng.generator.base.service.UserArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户文章表 服务层实现。
 *
 * @author admin
 * @since 2024-02-01
 */
@Service
public class UserArticleBaseServiceImpl extends ServiceImpl<UserArticleMapper, UserArticleBO> implements UserArticleBaseService {

}
