package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 会话消息表 实体类。
 *
 * @author admin
 * @since 2024-07-31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_session_message")
public class TSessionMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 消息ID
     */
    @Id
    private Long id;

    /**
     * 会话ID
     */
    private Long sessionId;

    /**
     * 发送人
     */
    private Long sender;

    /**
     * 消息内容
     */
    private String content;

    /**
     * 发送时间
     */
    private LocalDateTime sendTime;

    /**
     * 是否删除
     */
    private Boolean isDel;

}
