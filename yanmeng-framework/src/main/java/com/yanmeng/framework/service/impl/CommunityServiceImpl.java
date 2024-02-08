package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.entity.dto.CommunityDTO;
import com.yanmeng.generator.base.service.CommunityBaseService;
import com.yanmeng.generator.base.service.UserCommunityBaseService;
import com.yanmeng.generator.domain.entity.TCommunity;
import com.yanmeng.generator.domain.entity.TUserCommunity;
import com.yanmeng.framework.service.CommunityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * DATETIME: 2024/1/31 15:59
 * USER: admin
 **/
@Service
public class CommunityServiceImpl implements CommunityService {

    private final UserCommunityBaseService userCommunityBaseService;
    private final CommunityBaseService communityBaseService;

    @Override
    public List<CommunityDTO> getCommunityByUser(Long userId) {
        List<TUserCommunity> userCommunityList =  userCommunityBaseService.list(new QueryWrapper().eq("user_id", userId));
        List<Long> list = userCommunityList.stream().map(TUserCommunity::getCommunityId).toList();
        List<TCommunity> communityBOList = communityBaseService.listByIds(list);
        List<CommunityDTO> communityList = new ArrayList<>();
        for(TCommunity community : communityBOList){
            CommunityDTO communityDTO = new CommunityDTO();
            communityDTO.setName(community.getName());
            communityDTO.setImage(community.getImage());
            communityDTO.setCommunityId(community.getCommunityId());
            communityList.add(communityDTO);
        }
        return communityList;
    }

    @Autowired
    public CommunityServiceImpl(UserCommunityBaseService userCommunityBaseService, CommunityBaseService communityBaseService) {
        this.userCommunityBaseService = userCommunityBaseService;
        this.communityBaseService = communityBaseService;
    }
}
