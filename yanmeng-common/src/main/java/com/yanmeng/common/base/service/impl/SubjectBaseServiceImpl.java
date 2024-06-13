package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TSubject;
import com.yanmeng.common.base.mapper.SubjectBaseMapper;
import com.yanmeng.common.base.service.SubjectBaseService;
import org.springframework.stereotype.Service;

/**
 * 题单表 服务层实现。
 *
 * @author admin
 * @since 2024-06-13
 */
@Service
public class SubjectBaseServiceImpl extends ServiceImpl<SubjectBaseMapper, TSubject> implements SubjectBaseService {

}
