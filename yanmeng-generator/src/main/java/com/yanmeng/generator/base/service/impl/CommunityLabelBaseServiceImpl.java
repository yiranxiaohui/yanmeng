package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TCommunityLabel;
import com.yanmeng.generator.mapper.CommunityLabelMapper;
import com.yanmeng.generator.base.service.CommunityLabelBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区标签表 服务层实现。
 *
 * @author admin
 * @since 2024-02-14
 */
@Service
public class CommunityLabelBaseServiceImpl extends ServiceImpl<CommunityLabelMapper, TCommunityLabel> implements CommunityLabelBaseService {

}
