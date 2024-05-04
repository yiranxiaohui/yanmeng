package com.yanmeng.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.sql.Timestamp;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *  实体类。
 *
 * @author admin
 * @since 2024-05-04
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "t_chat_record")
public class TChatRecord implements Serializable {

    @Id(keyType = KeyType.Auto)
    private Long id;

    private String sessionId;

    private String role;

    private String content;

    private Timestamp timestamp;

}
