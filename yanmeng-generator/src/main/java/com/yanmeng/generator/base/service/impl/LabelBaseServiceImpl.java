package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.LabelBO;
import com.yanmeng.generator.mapper.LabelMapper;
import com.yanmeng.generator.base.service.LabelBaseService;
import org.springframework.stereotype.Service;

/**
 * 标签表 服务层实现。
 *
 * @author admin
 * @since 2024-02-01
 */
@Service
public class LabelBaseServiceImpl extends ServiceImpl<LabelMapper, LabelBO> implements LabelBaseService {

}
