package com.yanmeng.framework.domain.dto;

import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.TArticle;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DATETIME: 2024/2/14 10:43
 * USER: admin
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserArticleDTO {
    private UserDTO user;
    private ArticleDTO article;
    private List<ReviewDTO> review;
}