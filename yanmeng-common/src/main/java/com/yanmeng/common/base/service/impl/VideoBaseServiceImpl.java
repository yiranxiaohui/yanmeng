package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TVideo;
import com.yanmeng.common.base.mapper.VideoBaseMapper;
import com.yanmeng.common.base.service.VideoBaseService;
import org.springframework.stereotype.Service;

/**
 * 视频表 服务层实现。
 *
 * @author admin
 * @since 2024-09-11
 */
@Service
public class VideoBaseServiceImpl extends ServiceImpl<VideoBaseMapper, TVideo> implements VideoBaseService {

}
