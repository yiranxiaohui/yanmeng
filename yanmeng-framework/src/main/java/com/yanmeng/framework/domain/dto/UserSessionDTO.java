package com.yanmeng.framework.domain.dto;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.io.Serial;
import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Slf4j
@Builder
public class UserSessionDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 对方ID
     */
    private Long oppositeId;

    /**
     * 会话ID
     */
    private Long sessionId;

}
