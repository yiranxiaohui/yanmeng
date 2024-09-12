package com.yanmeng.framework.mapper;

import com.yanmeng.common.domain.dto.SessionMessageDTO;
import com.yanmeng.common.domain.entity.TMessage;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface MessageMapper {

    MessageMapper INSTANCE = Mappers.getMapper(MessageMapper.class);

    SessionMessageDTO toSessionMessageDTO(TMessage tMessage);

}
