package com.yanmeng.framework.domain.dto;

import com.yanmeng.common.domain.Result;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ArticleListDTO {
    private Integer code;
    private String msg;
    private List<Long> data;
}
