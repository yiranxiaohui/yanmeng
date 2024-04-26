package com.yanmeng.framework.service;

import com.yanmeng.common.domain.entity.TDict;

import java.util.List;

public interface DictService {
    List<TDict> getOptionsByName(String name);
}
