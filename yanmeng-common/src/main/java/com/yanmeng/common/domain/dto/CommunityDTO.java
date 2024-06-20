package com.yanmeng.common.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.StringSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.mybatisflex.annotation.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DATETIME: 2024/1/31 17:49
 * USER: admin
 **/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommunityDTO implements Serializable {
    /**
     * 社区ID
     */
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 社区名
     */
    private String name;

    /**
     * 社区图片地址
     */
    private String image;

    private UserDTO author;

}
