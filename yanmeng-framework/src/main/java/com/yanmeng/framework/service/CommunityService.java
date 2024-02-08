package com.yanmeng.framework.service;

import com.yanmeng.common.entity.dto.CommunityDTO;
import com.yanmeng.generator.entity.bo.CommunityBO;

import java.util.List;

/**
 * DATETIME: 2024/1/31 15:59
 * USER: admin
 **/
public interface CommunityService {
    List<CommunityDTO> getCommunityByUser(Long userId);
}
