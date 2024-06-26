package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *  实体类。
 *
 * @author admin
 * @since 2024-06-26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("courses")
public class TCourses implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer cid;

    private String scienceType;

    private String imgUrl;

    private String courseName;

    private String university;

    private String teacher;

    private String participants;

}
