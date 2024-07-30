package com.yanmeng.common.domain.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.yanmeng.common.domain.entity.TSessionMessage;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@ToString
@Builder
public class SessionDTO {

    /**
     * 会话ID
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long sessionId;
    /**
     * 对方用户
     */
    private UserDTO opposite;

    /**
     * 最新消息
     */
    private SessionMessageDTO latestMessage;
}
