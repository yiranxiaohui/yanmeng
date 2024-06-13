package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TRatings;
import com.yanmeng.common.base.mapper.RatingsBaseMapper;
import com.yanmeng.common.base.service.RatingsBaseService;
import org.springframework.stereotype.Service;

/**
 *  服务层实现。
 *
 * @author admin
 * @since 2024-06-13
 */
@Service
public class RatingsBaseServiceImpl extends ServiceImpl<RatingsBaseMapper, TRatings> implements RatingsBaseService {

}
