package com.yanmeng.common.mapstruct.mapper;

import com.yanmeng.common.domain.dto.CommunityDTO;
import com.yanmeng.common.domain.entity.TCommunity;
import com.yanmeng.common.domain.entity.TCommunityLabel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CommunityMapper {

    CommunityMapper INSTANCE = Mappers.getMapper(CommunityMapper.class);

    @Mapping(target = "author", ignore = true)
    CommunityDTO toCommunityDTO(TCommunity tCommunity);

    TCommunity toTCommunity(CommunityDTO communityDTO);

    TCommunityLabel toTCommunityLabel(TCommunity tCommunity);


}
