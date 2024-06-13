package com.yanmeng.common.converter.impl;

import com.yanmeng.common.converter.Converter;
import com.yanmeng.common.domain.dto.CommunityDTO;
import com.yanmeng.common.domain.entity.TCommunity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public class CommunityConverter implements Converter<CommunityDTO, TCommunity> {
    @Override
    public TCommunity convertToEntity(CommunityDTO dto) {
        return null;
    }

    @Override
    public CommunityDTO convertToDTO(TCommunity entity) {
        return null;
    }
}
