package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.DictBaseService;
import com.yanmeng.common.domain.entity.TDict;
import com.yanmeng.framework.service.DictService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DictServiceImpl implements DictService {
    private final DictBaseService dictBaseService;
    @Override
    public List<TDict> getOptionsByName(String name) {
        return dictBaseService.list(new QueryWrapper().eq("label", name));
    }
}
