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
 * 题单问题表 实体类。
 *
 * @author admin
 * @since 2024-08-17
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_subject_question")
public class TSubjectQuestion implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 题单ID
     */
    private Long subjectId;

    /**
     * 问题ID
     */
    private Long questionId;

}
