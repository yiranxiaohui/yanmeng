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
 * @since 2024-06-14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "average_courses")
public class TAverageCourses implements Serializable {

    private Integer cid;

    private Double avg;

}
