package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.CommunityDTO;
import com.yanmeng.common.domain.entity.*;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.mapstruct.mapper.CommunityMapper;
import com.yanmeng.common.utils.MinioUtils;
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
    private final MinioConfiguration minioConfig;

    /**
     * 获取指定用户下的社区列表
     * @param userId 用户ID
     * @return 社区列表
     */
    @Override
    public List<CommunityDTO> getCommunityByUserId(Long userId) {
        // 获取用户社区列表
        List<TUserCommunity> userCommunityList =  userCommunityBaseService.list(new QueryWrapper().eq("user_id", userId));
        if(!CollectionUtils.isEmpty(userCommunityList)) {
            // 社区ID列表
            List<Long> list = userCommunityList.stream().map(TUserCommunity::getCommunityId).toList();
            if(CollectionUtils.isEmpty(list)) return null;
            // 通过社区ID获取社区信息
            List<TCommunity> tCommunityList = communityBaseService.listByIds(list);
            List<CommunityDTO> communityList = new ArrayList<>();
            for(TCommunity tCommunity : tCommunityList){
                // 进行映射转换
                communityList.add(CommunityMapper.INSTANCE.toCommunityDTO(tCommunity));
            }
            return communityList;
        }
        return null;
    }

    /**
     * 通过社区ID获取标签列表
     * @param communityId 社区ID
     * @return 标签列表
     */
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
        List<TLabel> labelList = getLabelListById(community.getId());
        if(CollectionUtils.isEmpty(labelList)) return false;
        article.setLastTime(LocalDateTime.now());
        boolean t;
        if(null == article.getArticleId()){
            article.setArticleId(SnowflakeUtils.createId());
            article.setCreateTime(LocalDateTime.now());
            article.setTheme("null");
            t = articleBaseService.save(article);
            boolean save = articleLabelBaseService.save(new TArticleLabel(null, article.getArticleId(), labelList.get(0).getId()));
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
        return CommunityMapper.INSTANCE.toCommunityDTO(tCommunity);
    }

    @Override
    @Transactional
    public void saveCommunity(CommunityDTO communityDTO) {
        Long userId = (Long) request.getAttribute("userId");
        TCommunity tCommunity = CommunityMapper.INSTANCE.toTCommunity(communityDTO);
        tCommunity.setId(SnowflakeUtils.createId());
        tCommunity.setImage(minioConfig.getUrl() + "/community/default.png");
        tCommunity.setDelFlag(false);
        tCommunity.setCreateTime(LocalDateTime.now());
        communityBaseService.save(tCommunity);
        // 保存用户社区关联
        userCommunityBaseService.save(toTUserCommunity(userId, tCommunity.getId()));

        List<TLabel> labelList = labelBaseService.list(new QueryWrapper().eq("type", "Community"));
        if(!CollectionUtils.isEmpty(labelList)){
            for(TLabel tLabel : labelList){
                TCommunityLabel tCommunityLabel = new TCommunityLabel(SnowflakeUtils.createId(), tCommunity.getId(), tLabel.getId());
                // 保存社区标签
                communityLabelBaseService.save(tCommunityLabel);
            }
        }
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
                .build();
    }

    public List<TCommunityLabel> toCommunityLabelList(Long communityId) {
        List<TCommunityLabel> tCommunityLabelList = new ArrayList<>();
        return new ArrayList<>();
    }
}
