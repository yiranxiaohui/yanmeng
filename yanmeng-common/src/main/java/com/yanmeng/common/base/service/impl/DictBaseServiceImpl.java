package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TDict;
import com.yanmeng.common.base.mapper.DictBaseMapper;
import com.yanmeng.common.base.service.DictBaseService;
import org.springframework.stereotype.Service;

/**
 * 字典表 服务层实现。
 *
 * @author admin
 * @since 2024-06-13
 */
@Service
public class DictBaseServiceImpl extends ServiceImpl<DictBaseMapper, TDict> implements DictBaseService {

}
