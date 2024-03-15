package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TStudyRoom;
import com.yanmeng.generator.mapper.StudyRoomMapper;
import com.yanmeng.generator.base.service.StudyRoomBaseService;
import org.springframework.stereotype.Service;

/**
 * 自习室表 服务层实现。
 *
 * @author admin
 * @since 2024-03-06
 */
@Service
public class StudyRoomBaseServiceImpl extends ServiceImpl<StudyRoomMapper, TStudyRoom> implements StudyRoomBaseService {

}
