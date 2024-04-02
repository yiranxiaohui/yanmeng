package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TLabel;
import com.yanmeng.generator.mapper.LabelMapper;
import com.yanmeng.generator.base.service.LabelBaseService;
import org.springframework.stereotype.Service;

/**
 * 标签表 服务层实现。
 *
 * @author admin
 * @since 2024-04-02
 */
@Service
public class LabelBaseServiceImpl extends ServiceImpl<LabelMapper, TLabel> implements LabelBaseService {

}
