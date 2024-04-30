package com.yanmeng.common.domain.dto;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Data
@Builder
@Slf4j
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserForm {
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 性别（0男、1女、2未知）
     */
    private String sex;

    /**
     * 电话
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 角色列表
     */
    private List<Long> roles;

    /**
     * 状态
     */
    private Boolean status;
}
