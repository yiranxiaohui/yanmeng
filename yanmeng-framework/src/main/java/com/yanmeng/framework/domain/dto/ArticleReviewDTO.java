package com.yanmeng.framework.domain.dto;

import com.yanmeng.common.domain.dto.ArticleDTO;
import com.yanmeng.common.domain.dto.UserDTO;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ArticleReviewDTO {

    private ArticleDTO article;

    private UserDTO user;

    private ReviewDTO review;

}
