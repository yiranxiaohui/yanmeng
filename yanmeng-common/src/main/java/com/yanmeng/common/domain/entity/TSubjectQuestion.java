package com.yanmeng.common.domain.entity;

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
 * @since 2024-04-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_subject_question")
public class TSubjectQuestion implements Serializable {

    /**
     * 题单ID
     */
    private Long subjectId;

    /**
     * 问题ID
     */
    private Long questionId;

}
