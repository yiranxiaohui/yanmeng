package com.yanmeng.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.entity.dto.CommunityDTO;
import com.yanmeng.generator.base.service.CommunityBaseService;
import com.yanmeng.generator.base.service.UserCommunityBaseService;
import com.yanmeng.generator.entity.bo.CommunityBO;
import com.yanmeng.generator.entity.bo.UserCommunityBO;
import com.yanmeng.service.CommunityService;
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
        List<UserCommunityBO> userCommunityList =  userCommunityBaseService.list(new QueryWrapper().eq("user_id", userId));
        List<Long> list = userCommunityList.stream().map(UserCommunityBO::getCommunityId).toList();
        List<CommunityBO> communityBOList = communityBaseService.listByIds(list);
        List<CommunityDTO> communityList = new ArrayList<>();
        for(CommunityBO communityBO : communityBOList){
            CommunityDTO communityDTO = new CommunityDTO();
            communityDTO.setName(communityBO.getName());
            communityDTO.setImage(communityBO.getImage());
            communityDTO.setCommunityId(communityBO.getCommunityId());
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
