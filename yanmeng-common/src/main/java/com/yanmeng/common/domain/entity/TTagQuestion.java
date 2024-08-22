package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 标签题目表 实体类。
 *
 * @author admin
 * @since 2024-08-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_tag_question")
public class TTagQuestion implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 标签ID
     */
    private Long tagId;

    /**
     * 题目ID
     */
    private Long questionId;

}
