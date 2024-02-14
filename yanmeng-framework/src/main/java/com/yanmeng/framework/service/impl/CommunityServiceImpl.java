package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.entity.dto.CommunityDTO;
import com.yanmeng.framework.domain.dto.ArticleDTO;
import com.yanmeng.generator.base.service.*;
import com.yanmeng.generator.domain.entity.*;
import com.yanmeng.framework.service.CommunityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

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
    private final CommunityLabelBaseService communityLabelBaseService;
    private final LabelBaseService labelBaseService;
    private final ArticleLabelBaseService articleLabelBaseService;
    private final ArticleBaseService articleBaseService;
    private final UserBaseService userBaseService;

    @Override
    public List<CommunityDTO> getCommunityByUserId(Long userId) {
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

    @Override
    public List<TLabel> getLabelListById(Long communityId) {
        List<TCommunityLabel> comunityLabelList = communityLabelBaseService.list(new QueryWrapper().eq("community_id", communityId));
        List<Long> list = comunityLabelList.stream().map(TCommunityLabel::getLabelId).toList();
        List<TLabel> tLabelList = null;
        if(!CollectionUtils.isEmpty(list)) tLabelList = labelBaseService.listByIds(list);
        return tLabelList;
    }

    @Override
    public List<ArticleDTO> getArticleListByLabelId(Long labelId) {
        List<TArticleLabel> articleLabelList = articleLabelBaseService.list(new QueryWrapper().eq("label_id", labelId));
        List<Long> articleIdList = articleLabelList.stream().map(TArticleLabel::getArticleId).toList();
        List<TArticle> articleList = null;
        if(!CollectionUtils.isEmpty(articleIdList)) articleList = articleBaseService.listByIds(articleIdList);
        if(CollectionUtils.isEmpty(articleList)) return null;
        List<ArticleDTO> articleDTOList = new ArrayList<>();
        List<Long> authorList = articleList.stream().map(TArticle::getAuthor).toList();
        List<TUser> userList = new ArrayList<>();
        for(Long i : authorList){
            TUser user = userBaseService.getById(i);
            userList.add(user);
        }
        for (int i = 0; i < articleList.size(); i++){
            articleDTOList.add(new ArticleDTO(userList.get(i), articleList.get(i)));
        }
        return articleDTOList;
    }

    @Autowired
    public CommunityServiceImpl(UserCommunityBaseService userCommunityBaseService, CommunityBaseService communityBaseService, CommunityLabelBaseService communityLabelBaseService, LabelBaseService labelBaseService, ArticleLabelBaseService articleLabelBaseService, ArticleBaseService articleBaseService, UserBaseService userBaseService) {
        this.userCommunityBaseService = userCommunityBaseService;
        this.communityBaseService = communityBaseService;
        this.communityLabelBaseService = communityLabelBaseService;
        this.labelBaseService = labelBaseService;
        this.articleLabelBaseService = articleLabelBaseService;
        this.articleBaseService = articleBaseService;
        this.userBaseService = userBaseService;
    }
}
