package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserRecommendations;
import com.yanmeng.common.base.mapper.UserRecommendationsBaseMapper;
import com.yanmeng.common.base.service.UserRecommendationsBaseService;
import org.springframework.stereotype.Service;

/**
 *  服务层实现。
 *
 * @author admin
 * @since 2024-06-14
 */
@Service
public class UserRecommendationsBaseServiceImpl extends ServiceImpl<UserRecommendationsBaseMapper, TUserRecommendations> implements UserRecommendationsBaseService {

}
