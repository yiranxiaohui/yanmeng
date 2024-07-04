package com.yanmeng.common.mapstruct.mapper;

import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.entity.TUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDTO toUserDTO(TUser tUser);

    List<UserDTO> toUserDTOList(List<TUser> tUserList);

}
