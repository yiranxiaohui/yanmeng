package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.*;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.domain.dto.ArticleListDTO;
import com.yanmeng.framework.domain.dto.ArticleReviewDTO;
import com.yanmeng.framework.domain.dto.ReviewDTO;
import com.yanmeng.framework.domain.dto.UserArticleDTO;
import com.yanmeng.framework.mapper.ArticleMapper;
import com.yanmeng.framework.service.ArticleService;
import com.yanmeng.framework.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyle.block;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {
    private final ArticleBaseService articleBaseService;
    private final ArticleLikeBaseService articleLikeBaseService;
    private final HttpServletRequest request;
    private final UserArticleBaseService userArticleBaseService;
    private final UserBaseService userBaseService;
    private final ArticleReviewBaseService articleReviewBaseService;
    private final ReviewBaseService reviewBaseService;
    private final UserService userService;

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
    public void like(Long articleId, Long userId) {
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
    public UserDTO getUserDTOByArticleId(Long articleId) {
        TUserArticle tUserArticle = userArticleBaseService.getOne(new QueryWrapper().eq("article_id", articleId));
        if(!ObjectUtils.isEmpty(tUserArticle)){
            return userService.getUserDTO(tUserArticle.getUserId());
        }
        return null;
    }

    @Override
    public UserArticleDTO getInfo(Long articleId) {
        Long userId = (Long) request.getAttribute("userId");
        UserArticleDTO userArticleDTO = UserArticleDTO.builder().build();
        TArticle tArticle = articleBaseService.getById(articleId);
        ArticleDTO articleDTO = ArticleMapper.INSTANCE.toArticleDTO(tArticle);
        userArticleDTO.setArticle(articleDTO);
        TUserArticle tUserArticle = userArticleBaseService.getOne(new QueryWrapper().eq("article_id", articleId));
        articleDTO.setLikeNum(getLikeNum(articleId));
        articleDTO.setIsLike(checkIsLike(articleId));
//        userArticleDTO.setReview(getReviewDTO(articleId));
        if(!ObjectUtils.isEmpty(tUserArticle)){
            userArticleDTO.setUser(userService.getUserDTO(tUserArticle.getUserId()));
        }
        return userArticleDTO;
    }

    @Override
    public List<UserArticleDTO> getRecommendList() {
        Long userId = (Long) request.getAttribute("userId");
        if(checkUserIsLike(userId)) {
            WebClient webClient = WebClient.create();
            Mono<ArticleListDTO> mono = webClient.get()
                    .uri("http://120.25.125.227:16800/article/recommend?user_id=" + userId)
                    .retrieve()
                    .bodyToMono(ArticleListDTO.class);
            ArticleListDTO block = mono.block();
            if (block != null) {
                List<TArticle> tArticleList = articleBaseService.listByIds(block.getList());
                return getUserArticleDTOList(tArticleList);
            }
        } else {
            List<TArticle> list = articleBaseService.list();
            if(!list.isEmpty()) {
                List<Long> idList = list.stream().map(TArticle::getId).toList();
                int size = list.size();
                List<Long> longs = idList;
                if(size > 5){
                    longs = randomSelect(idList, 5);
                }
                List<TArticle> tArticleList = articleBaseService.listByIds(longs);
                return getUserArticleDTOList(tArticleList);
            }
        }
        return null;
    }

    public List<UserArticleDTO> getUserArticleDTOList(List<TArticle> tArticleList) {
        List<UserArticleDTO> userArticleDTOList = new ArrayList<>();
        if(!CollectionUtils.isEmpty(tArticleList)) {
            tArticleList.forEach(tArticle -> {
                UserDTO userDTO = getUserDTOByArticleId(tArticle.getId());
                ArticleDTO articleDTO = ArticleMapper.INSTANCE.toArticleDTO(tArticle);
                articleDTO.setLikeNum(getLikeNum(articleDTO.getId()));
                articleDTO.setIsLike(checkIsLike(articleDTO.getId()));
                UserArticleDTO userArticleDTO = UserArticleDTO.builder()
                        .user(userDTO)
                        .article(articleDTO)
                        .build();
                userArticleDTOList.add(userArticleDTO);
            });
            return userArticleDTOList;
        }else return null;
    }

    @Override
    public List<ArticleReviewDTO> getArticleReviewList(Long articleId) {
        List<TArticleReview> articleReviewList = articleReviewBaseService.list(new QueryWrapper().eq("article_id", articleId));
        if(CollectionUtils.isEmpty(articleReviewList)) throw new GlobalException(Status.ARTICLEREVIEWNOTFOUND);
        List<ArticleReviewDTO> articleReviewDTOList = new ArrayList<>();
        articleReviewList.forEach(articleReview -> {
            UserDTO userDTO = userService.getUserDTO(articleReview.getUserId());
            TReview tReview = reviewBaseService.getById(articleReview.getReviewId());
            ReviewDTO reviewDTO = ArticleMapper.INSTANCE.toReviewDTO(tReview);
            articleReviewDTOList.add(ArticleReviewDTO.builder()
                            .user(userDTO)
                            .review(reviewDTO)
                    .build());
        });
        return articleReviewDTOList;
    }

    @Transactional
    @Override
    public void publishArticleReview(ArticleReviewDTO articleReviewDTO) {
        Long userId = (Long) request.getAttribute("userId");
        TReview tReview = ArticleMapper.INSTANCE.toTReview(articleReviewDTO.getReview());
        tReview.setId(SnowflakeUtils.createId());
        tReview.setTime(LocalDateTime.now());
        tReview.setIsDel(false);
        boolean saveArticleReview = articleReviewBaseService.save(TArticleReview.builder()
                .id(SnowflakeUtils.createId())
                .articleId(articleReviewDTO.getArticle().getId())
                .userId(userId)
                .reviewId(tReview.getId())
                .build());
        boolean saveReview = reviewBaseService.save(tReview);
        if(!saveArticleReview || !saveReview) throw new GlobalException(Status.ARTICLEREVIEPUBLISHERROR);
    }

    @Override
    public List<ArticleDTO> getArticleList() {
        Long userId = (Long) request.getAttribute("userId");
        List<TUserArticle> tUserArticleList = userArticleBaseService.list(new QueryWrapper().eq("user_id", userId));
        if(CollectionUtils.isEmpty(tUserArticleList)) throw new GlobalException(Status.ARTICLENOTFOUND);
        List<TArticle> tArticleList = articleBaseService.listByIds(tUserArticleList.stream().map(TUserArticle::getArticleId).toList());
        if(CollectionUtils.isEmpty(tArticleList)) throw new GlobalException(Status.ARTICLENOTFOUND);
        List<ArticleDTO> articleDTOList = new ArrayList<>();
        tArticleList.forEach(tArticle -> {
            ArticleDTO articleDTO = ArticleMapper.INSTANCE.toArticleDTO(tArticle);
            articleDTO.setIsLike(checkIsLike(articleDTO.getId()));
            articleDTO.setLikeNum(getLikeNum(articleDTO.getId()));
            articleDTOList.add(articleDTO);
        });
        return articleDTOList;
    }

    /**
     * 检查用户是否喜欢该文章
     * @param articleId 文章ID
     * @return 判断值
     */
    public boolean checkIsLike(Long articleId) {
        Long userId = (Long) request.getAttribute("userId");
        return articleLikeBaseService.exists(new QueryWrapper().eq("liker", userId).eq("article_id", articleId));
    }

    public List<ReviewDTO> getReviewDTO(Long articleId) {
        List<TArticleReview> articleReviewList = articleReviewBaseService.list(new QueryWrapper().eq("article_id", articleId));
        if(articleReviewList.isEmpty()) return null;
        List<TReview> tReviews = reviewBaseService.listByIds(articleReviewList.stream().map(TArticleReview::getReviewId).toList());
        return ArticleMapper.INSTANCE.toReviewDTOList(tReviews);
    }

    /**
     * 检查用户是否点赞过文章
     * @return 判断
     */
    public boolean checkUserIsLike(Long userId) {
        return articleLikeBaseService.exists(new QueryWrapper().eq("liker", userId));
    }

    /**
     * 在没有用户基础数据的时候，利用洗牌算法，进行随机推荐
     * @param list 文章列表
     * @return 随机推荐后的文章列表
     */
    public List<Long> randomSelect(List<Long> list, int n) {
        Random random = new Random();
        List<Long> tempList = new ArrayList<>(list);
        // Fisher-Yates 洗牌算法应用在前 n 个元素
        for (int i = 0; i < n; i++) {
            int randomIndex = i + random.nextInt(tempList.size() - i);
            Collections.swap(tempList, i, randomIndex);
        }
        // 返回前 n 个元素
        return tempList.subList(0, n);
    }
}
