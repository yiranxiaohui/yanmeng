package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TReview;
import com.yanmeng.common.base.mapper.ReviewBaseMapper;
import com.yanmeng.common.base.service.ReviewBaseService;
import org.springframework.stereotype.Service;

/**
 * 评论表 服务层实现。
 *
 * @author admin
 * @since 2024-08-19
 */
@Service
public class ReviewBaseServiceImpl extends ServiceImpl<ReviewBaseMapper, TReview> implements ReviewBaseService {

}
