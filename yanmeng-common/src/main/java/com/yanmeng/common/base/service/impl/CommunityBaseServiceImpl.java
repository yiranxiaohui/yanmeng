package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TCommunity;
import com.yanmeng.common.base.mapper.CommunityBaseMapper;
import com.yanmeng.common.base.service.CommunityBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区表 服务层实现。
 *
 * @author admin
 * @since 2024-06-14
 */
@Service
public class CommunityBaseServiceImpl extends ServiceImpl<CommunityBaseMapper, TCommunity> implements CommunityBaseService {

}
