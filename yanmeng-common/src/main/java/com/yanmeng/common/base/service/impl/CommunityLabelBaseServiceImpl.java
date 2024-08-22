package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TCommunityLabel;
import com.yanmeng.common.base.mapper.CommunityLabelBaseMapper;
import com.yanmeng.common.base.service.CommunityLabelBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区标签表 服务层实现。
 *
 * @author admin
 * @since 2024-08-22
 */
@Service
public class CommunityLabelBaseServiceImpl extends ServiceImpl<CommunityLabelBaseMapper, TCommunityLabel> implements CommunityLabelBaseService {

}
