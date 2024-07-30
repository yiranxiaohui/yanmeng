package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TTag;
import com.yanmeng.common.base.mapper.TagBaseMapper;
import com.yanmeng.common.base.service.TagBaseService;
import org.springframework.stereotype.Service;

/**
 * 标签表 服务层实现。
 *
 * @author admin
 * @since 2024-07-30
 */
@Service
public class TagBaseServiceImpl extends ServiceImpl<TagBaseMapper, TTag> implements TagBaseService {

}
