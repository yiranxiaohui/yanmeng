package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.ArticleBaseService;
import com.yanmeng.common.base.service.ArticleLikeBaseService;
import com.yanmeng.common.base.service.UserArticleBaseService;
import com.yanmeng.common.base.service.UserBaseService;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.common.domain.entity.TArticleLike;
import com.yanmeng.common.domain.entity.TUser;
import com.yanmeng.common.domain.entity.TUserArticle;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.mapstruct.mapper.ArticleMapper;
import com.yanmeng.common.mapstruct.mapper.UserMapper;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.domain.dto.ArticleListDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
import com.yanmeng.framework.service.ArticleService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {
    private final ArticleBaseService articleBaseService;
    private final ArticleLikeBaseService articleLikeBaseService;
    private final HttpServletRequest request;
    private final UserArticleBaseService userArticleBaseService;
    private final UserBaseService userBaseService;

    /**
     * 点赞
     * @param articleId 文章ID
     */
    @Override
    @Transactional
    public void like(Long articleId) {
        Long userId = (Long) request.getAttribute("userId");
        TArticleLike tArticleLike = TArticleLike.builder()
                .liker(userId)
                .articleId(articleId)
                .id(SnowflakeUtils.createId())
                .build();
        boolean exists = articleLikeBaseService.exists(new QueryWrapper().eq("article_id", articleId).eq("liker", userId));
        if(exists) {
            throw new GlobalException(Status.LIKEERROR);
        }else {
            articleLikeBaseService.save(tArticleLike);
        }
    }

    @Override
    public Integer getLikeNum(Long articleId) {
        long count = articleLikeBaseService.count(new QueryWrapper().eq("article_id", articleId));
        return Math.toIntExact(count);
    }

    @Override
    public UserDTO getUserDTO(Long articleId) {
        TUserArticle tUserArticle = userArticleBaseService.getOne(new QueryWrapper().eq("article_id", articleId));
        if(!ObjectUtils.isEmpty(tUserArticle)){
            TUser tUser = userBaseService.getById(tUserArticle.getUserId());
            return UserMapper.INSTANCE.toUserDTO(tUser);
        }
        return null;
    }

    @Override
    public UserArticleDTO getInfo(Long articleId) {
        UserArticleDTO userArticleDTO = UserArticleDTO.builder().build();
        TArticle tArticle = articleBaseService.getById(articleId);
        ArticleDTO articleDTO = ArticleMapper.INSTANCE.toArticleDTO(tArticle);
        userArticleDTO.setArticle(articleDTO);
        TUserArticle tUserArticle = userArticleBaseService.getOne(new QueryWrapper().eq("article_id", articleId));
        articleDTO.setLikeNum(getLikeNum(articleId));
        if(!ObjectUtils.isEmpty(tUserArticle)){
            TUser tUser = userBaseService.getById(tUserArticle.getUserId());
            UserDTO userDTO = UserMapper.INSTANCE.toUserDTO(tUser);
            userArticleDTO.setUser(userDTO);
        }
        return userArticleDTO;
    }

    @Override
    public List<UserArticleDTO> getRecommendList() {
        Long userId = (Long) request.getAttribute("userId");
        WebClient webClient = WebClient.create();
        Mono<ArticleListDTO> mono = webClient.get()
                .uri("http://120.25.125.227:16800/article/recommend?user_id=" + userId)
                .retrieve()
                .bodyToMono(ArticleListDTO.class);
        ArticleListDTO block = mono.block();
        if (block != null) {
            List<TArticle> tArticleList = articleBaseService.listByIds(block.getList());
            List<UserArticleDTO> userArticleDTOList = getUserArticleDTOList(tArticleList);
            return userArticleDTOList;
        }
        return null;
    }

    public List<UserArticleDTO> getUserArticleDTOList(List<TArticle> tArticleList) {
        List<UserArticleDTO> userArticleDTOList = new ArrayList<>();
        if(!CollectionUtils.isEmpty(tArticleList)) {
            tArticleList.forEach(tArticle -> {
                UserDTO userDTO = getUserDTO(tArticle.getId());
                ArticleDTO articleDTO = ArticleMapper.INSTANCE.toArticleDTO(tArticle);
                articleDTO.setLikeNum(getLikeNum(articleDTO.getId()));
                articleDTO.setIsLike(checkIsLike(userDTO.getId(), articleDTO.getId()));
                UserArticleDTO userArticleDTO = UserArticleDTO.builder()
                        .user(userDTO)
                        .article(articleDTO)
                        .build();
                userArticleDTOList.add(userArticleDTO);
            });
            return userArticleDTOList;
        }else return null;
    }

    public Boolean checkIsLike(Long userId, Long articleId) {
        return articleLikeBaseService.exists(new QueryWrapper().eq("liker", userId).eq("article_id", articleId));
    }
}
