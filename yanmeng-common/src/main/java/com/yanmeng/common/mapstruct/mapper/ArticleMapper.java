package com.yanmeng.common.mapstruct.mapper;

import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.common.domain.entity.TArticle;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ArticleMapper {

    ArticleMapper INSTANCE = Mappers.getMapper(ArticleMapper.class);

    ArticleDTO toArticleDTO(TArticle tArticle);

}
