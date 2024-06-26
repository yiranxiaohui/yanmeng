package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TLabel;
import com.yanmeng.common.base.mapper.LabelBaseMapper;
import com.yanmeng.common.base.service.LabelBaseService;
import org.springframework.stereotype.Service;

/**
 * 标签表 服务层实现。
 *
 * @author admin
 * @since 2024-06-26
 */
@Service
public class LabelBaseServiceImpl extends ServiceImpl<LabelBaseMapper, TLabel> implements LabelBaseService {

}
