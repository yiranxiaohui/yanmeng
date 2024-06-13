package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.CommunityDTO;
import com.yanmeng.common.domain.entity.*;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
import com.yanmeng.framework.service.CommunityService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * DATETIME: 2024/1/31 15:59
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
public class CommunityServiceImpl implements CommunityService {

    private final UserCommunityBaseService userCommunityBaseService;
    private final CommunityBaseService communityBaseService;
    private final CommunityLabelBaseService communityLabelBaseService;
    private final LabelBaseService labelBaseService;
    private final ArticleLabelBaseService articleLabelBaseService;
    private final ArticleBaseService articleBaseService;
    private final UserBaseService userBaseService;
    private final HttpServletRequest request;

    @Override
    public List<CommunityDTO> getCommunityByUserId(Long userId) {
        List<TUserCommunity> userCommunityList =  userCommunityBaseService.list(new QueryWrapper().eq("user_id", userId));
        if(!CollectionUtils.isEmpty(userCommunityList)) {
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
        return null;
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
    public List<UserArticleDTO> getArticleListByLabelId(Long labelId) {
        List<TArticleLabel> articleLabelList = articleLabelBaseService.list(new QueryWrapper().eq("label_id", labelId));
        List<Long> articleIdList = articleLabelList.stream().map(TArticleLabel::getArticleId).toList();
        List<TArticle> articleList = null;
        if(!CollectionUtils.isEmpty(articleIdList)) articleList = articleBaseService.listByIds(articleIdList);
        if(CollectionUtils.isEmpty(articleList)) return null;
        List<UserArticleDTO> articleDTOList = new ArrayList<>();
        List<Long> authorList = articleList.stream().map(TArticle::getAuthor).toList();
        List<TUser> userList = new ArrayList<>();
        for(Long i : authorList){
            TUser user = userBaseService.getById(i);
            userList.add(user);
        }
        for (int i = 0; i < articleList.size(); i++){
            articleDTOList.add(new UserArticleDTO(userList.get(i), articleList.get(i)));
        }
        Collections.reverse(articleDTOList);
        return articleDTOList;
    }

    @Override
    public TArticle getArticleById(Long articleId) {
        TArticle article = articleBaseService.getById(articleId);
        return article;
    }

    @Override
    @Transactional
    public boolean articleEdit(TCommunity community, TArticle article) {
        List<TLabel> labelList = getLabelListById(community.getCommunityId());
        if(CollectionUtils.isEmpty(labelList)) return false;
        article.setLastTime(LocalDateTime.now());
        boolean t;
        if(null == article.getArticleId()){
            article.setArticleId(SnowflakeUtils.createId());
            article.setCreateTime(LocalDateTime.now());
            article.setTheme("null");
            t = articleBaseService.save(article);
            boolean save = articleLabelBaseService.save(new TArticleLabel(null, article.getArticleId(), labelList.get(0).getLabelId()));
            t = (t && save);
        }else {
            t = articleBaseService.updateById(article);
        }
        return t;
    }

    @Override
    public CommunityDTO getCommunityInfoById(Long communityId) {
        TCommunity tCommunity = communityBaseService.getById(communityId);
        if(ObjectUtils.isEmpty(tCommunity)){
            throw new GlobalException(Status.SELECTERROR);
        }
        CommunityDTO communityDTO = toCommunityDTO(tCommunity);
        return communityDTO;
    }

    @Override
    @Transactional
    public void saveCommunity(CommunityDTO communityDTO) {
        Long userId = (Long) request.getAttribute("userId");
        TCommunity tCommunity = toTCommunity(communityDTO, userId);
        communityBaseService.save(tCommunity);

        userCommunityBaseService.save(toTUserCommunity(userId, tCommunity.getCommunityId()));
        communityLabelBaseService.save(toTCommunityLabel(tCommunity.getCommunityId()));

    }

    public CommunityDTO toCommunityDTO(TCommunity tCommunity){
        return CommunityDTO.builder()
                .communityId(tCommunity.getCommunityId())
                .name(tCommunity.getName())
                .image(tCommunity.getImage())
                .build();
    }

    public TCommunity toTCommunity(CommunityDTO communityDTO, Long userId){
        return TCommunity.builder()
                .communityId(SnowflakeUtils.createId())
                .image("/static/log.png")
                .createBy(userId)
                .name(communityDTO.getName())
                .createTime(LocalDateTime.now())
                .delFlag("0")
                .build();
    }

    public TUserCommunity toTUserCommunity(Long userId, Long communityId){
        return TUserCommunity.builder()
                .userId(userId)
                .communityId(communityId)
                .build();
    }

    public TCommunityLabel toTCommunityLabel(Long communityId){
        return TCommunityLabel.builder()
                .communityId(communityId)
                .labelId(100001L)
                .build();
    }
}
