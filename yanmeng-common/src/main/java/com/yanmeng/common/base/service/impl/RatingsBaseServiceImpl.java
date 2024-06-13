package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TRatings;
import com.yanmeng.common.base.mapper.RatingsMapper;
import com.yanmeng.common.base.service.RatingsBaseService;
import org.springframework.stereotype.Service;

/**
 *  服务层实现。
 *
 * @author admin
 * @since 2024-06-13
 */
@Service
public class RatingsBaseServiceImpl extends ServiceImpl<RatingsMapper, TRatings> implements RatingsBaseService {

}
