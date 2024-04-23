package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TTag;
import com.yanmeng.common.mapper.TagMapper;
import com.yanmeng.common.base.service.TagBaseService;
import org.springframework.stereotype.Service;

/**
 * 标签表 服务层实现。
 *
 * @author admin
 * @since 2024-04-22
 */
@Service
public class TagBaseServiceImpl extends ServiceImpl<TagMapper, TTag> implements TagBaseService {

}
