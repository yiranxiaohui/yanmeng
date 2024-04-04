package com.yanmeng.generator.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yanmeng.common.domain.ChatRecord;
import com.yanmeng.common.domain.dto.HistoryItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ChatRecordMapper extends BaseMapper<ChatRecord> {

    @Select("select role, content from t_chat_record where session_id = #{sessionId}")
    List<HistoryItem> selectBySessionId(String sessionId);
}