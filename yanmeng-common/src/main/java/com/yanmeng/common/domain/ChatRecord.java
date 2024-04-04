package com.yanmeng.common.domain;

import com.mybatisflex.annotation.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(value = "t_chat_record")
public class ChatRecord {
    private Long id;
    private String sessionId; // 会话ID
    private String role; // 用户
    private String content; // 问题和回答
    private Timestamp timestamp; // 时间戳

}