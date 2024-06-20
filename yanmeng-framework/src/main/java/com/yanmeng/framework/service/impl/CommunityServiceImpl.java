package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.common.domain.dto.CommunityDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.*;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.mapstruct.mapper.ArticleMapper;
import com.yanmeng.common.mapstruct.mapper.CommunityMapper;
import com.yanmeng.common.mapstruct.mapper.UserMapper;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.domain.dto.CommunityArticleDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
import com.yanmeng.framework.service.ArticleService;
import com.yanmeng.framework.service.CommunityService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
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
    private final ArticleLikeBaseService articleLikeBaseService;
    private final ArticleBaseService articleBaseService;
    private final UserBaseService userBaseService;
    private final HttpServletRequest request;
    private final MinioConfiguration minioConfig;
    private final CommunityLabelArticleBaseService communityLabelArticleBaseService;
    private final ArticleService articleService;
    private final UserArticleBaseService userArticleBaseService;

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
            return getCommunityDTOByUserCommunity(userCommunityList);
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

    /**
     * 获取用户文章列表
     * @param communityId 社区ID
     * @param labelId 标签ID
     * @return 用户文章列表
     */
    @Override
    public List<UserArticleDTO> getArticleList(Long communityId, Long labelId) {
        // 获取指定社区，指定标签下的所有文章
        List<TCommunityLabelArticle> communityLabelArticleList = communityLabelArticleBaseService.list(new QueryWrapper().eq("community_id", communityId).eq("label_id", labelId));
        if(!CollectionUtils.isEmpty(communityLabelArticleList)){
            // 文章ID列表
            List<Long> articleIdList = communityLabelArticleList.stream().map(TCommunityLabelArticle::getArticleId).toList();
            // 获取文章列表
            List<TArticle> tArticleList = articleBaseService.listByIds(articleIdList);
            List<UserArticleDTO> userArticleDTOList = new ArrayList<>();
            for(TArticle tArticle : tArticleList){
                UserDTO userDTO = articleService.getUserDTO(tArticle.getId());
                ArticleDTO articleDTO = ArticleMapper.INSTANCE.toArticleDTO(tArticle);
                articleDTO.setLikeNum(articleService.getLikeNum(articleDTO.getId()));
                userArticleDTOList.add(UserArticleDTO.builder().user(userDTO).article(articleDTO).build());
            }
            return userArticleDTOList;
        }
        return null;
    }

    @Override
    public TArticle getArticleById(Long articleId) {
        TArticle article = articleBaseService.getById(articleId);
        return article;
    }

    @Override
    @Transactional
    public void articleEdit(CommunityArticleDTO communityArticleDTO) {
        boolean status;
        Long userId = (Long) request.getAttribute("userId");
//        communityArticleDTO.getArticle().setAuthor(userId);
        TArticle article = communityArticleDTO.getArticle();
        if(article.getId() == null){
            article.setId(SnowflakeUtils.createId());
            article.setCreateTime(LocalDateTime.now());
            article.setLastTime(LocalDateTime.now());
            TCommunityLabelArticle build = TCommunityLabelArticle.builder()
                    .id(SnowflakeUtils.createId())
                    .communityId(communityArticleDTO.getCommunityId())
                    .labelId(communityArticleDTO.getLabelId())
                    .articleId(communityArticleDTO.getArticle().getId())
                    .build();
            status = communityLabelArticleBaseService.save(build);
            status = status ? articleBaseService.save(article) : status;
            TUserArticle tUserArticle = TUserArticle.builder()
                    .id(SnowflakeUtils.createId())
                    .userId(userId)
                    .articleId(article.getId())
                    .build();
            status = status ? userArticleBaseService.save(tUserArticle) : status;
            if(!status) throw new GlobalException(Status.SAVEERROR);
        }else {
            status = articleBaseService.updateById(article);
            if(!status) throw new GlobalException(Status.UPDATEERROR);
        }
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

    @Override
    public List<CommunityDTO> getAllCommunity() {
        // 获取用户社区列表
        List<TUserCommunity> userCommunityList =  userCommunityBaseService.list();
        if(!CollectionUtils.isEmpty(userCommunityList)) {
            return getCommunityDTOByUserCommunity(userCommunityList);
        }
        return null;
    }

    /**
     * 获取指定作者所有的社区信息
     * @param userCommunityList 作者社区映射关系
     * @return 作者所有的社区信息
     */
    public List<CommunityDTO> getCommunityDTOByUserCommunity(List<TUserCommunity> userCommunityList) {
        List<CommunityDTO> communityList = new ArrayList<>();
        for(TUserCommunity tUserCommunity : userCommunityList) {
            // 获取社区信息
            TCommunity tCommunity = communityBaseService.getById(tUserCommunity.getCommunityId());
            // 获取作者信息
            TUser tUser = userBaseService.getById(tUserCommunity.getUserId());
            if(!ObjectUtils.isEmpty(tCommunity) && !ObjectUtils.isEmpty(tUser)){
                // 设置社区信息
                CommunityDTO communityDTO = CommunityMapper.INSTANCE.toCommunityDTO(tCommunity);
                // 设置作者信息
                communityDTO.setAuthor(UserMapper.INSTANCE.toUserDTO(tUser));
                // 添加到集合
                communityList.add(communityDTO);
            }
        }
        // 返回集合
        return communityList;
    }

    public TUserCommunity toTUserCommunity(Long userId, Long communityId){
        return TUserCommunity.builder()
                .userId(userId)
                .communityId(communityId)
                .build();
    }

}
