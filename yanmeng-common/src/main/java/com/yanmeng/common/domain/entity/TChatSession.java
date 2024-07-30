package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 聊天会话表 实体类。
 *
 * @author admin
 * @since 2024-07-30
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_chat_session")
public class TChatSession implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 会话ID
     */
    @Id
    private Long sessionId;

    /**
     * 接收者ID
     */
    private Long accepterId;

    /**
     * 发送者ID
     */
    private Long senderId;

}
