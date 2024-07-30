package com.yanmeng.common.mapstruct.mapper;

import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.TUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface MessageMapper {

    MessageMapper INSTANCE = Mappers.getMapper(MessageMapper.class);

    UserDTO toUserDTO(TUser tUser);

}
