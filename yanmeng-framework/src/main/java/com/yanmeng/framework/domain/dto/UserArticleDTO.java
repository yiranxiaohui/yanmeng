package com.yanmeng.framework.domain.dto;

import com.yanmeng.generator.domain.entity.TArticle;
import com.yanmeng.generator.domain.entity.TUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DATETIME: 2024/2/14 10:43
 * USER: admin
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserArticleDTO {
    private TUser user;
    private TArticle article;
}
