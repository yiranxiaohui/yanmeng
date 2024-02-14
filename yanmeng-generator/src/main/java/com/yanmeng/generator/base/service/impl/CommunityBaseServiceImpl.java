package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TCommunity;
import com.yanmeng.generator.mapper.CommunityMapper;
import com.yanmeng.generator.base.service.CommunityBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区表 服务层实现。
 *
 * @author admin
 * @since 2024-02-14
 */
@Service
public class CommunityBaseServiceImpl extends ServiceImpl<CommunityMapper, TCommunity> implements CommunityBaseService {

}
