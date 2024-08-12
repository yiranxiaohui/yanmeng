package com.yanmeng.framework.mapper;

import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.common.domain.entity.TArticle;
import com.yanmeng.common.domain.entity.TReview;
import com.yanmeng.framework.domain.dto.ReviewDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ArticleMapper {

    ArticleMapper INSTANCE = Mappers.getMapper(ArticleMapper.class);

    ArticleDTO toArticleDTO(TArticle tArticle);

    ReviewDTO toReviewDTO(TReview tReview);

    TReview toTReview(ReviewDTO reviewDTO);

    List<ReviewDTO> toReviewDTOList(List<TReview> tReviewList);

    List<ArticleDTO> toArticleDTOList(List<TArticle> tArticleList);
}
