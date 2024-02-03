package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.StudyRoomBO;
import com.yanmeng.generator.mapper.StudyRoomMapper;
import com.yanmeng.generator.base.service.StudyRoomBaseService;
import org.springframework.stereotype.Service;

/**
 * 自习室表 服务层实现。
 *
 * @author admin
 * @since 2024-02-01
 */
@Service
public class StudyRoomBaseServiceImpl extends ServiceImpl<StudyRoomMapper, StudyRoomBO> implements StudyRoomBaseService {

}
