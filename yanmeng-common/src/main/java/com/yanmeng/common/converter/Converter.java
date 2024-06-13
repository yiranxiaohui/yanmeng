package com.yanmeng.common.converter;

public interface Converter<D,E>{
    E convertToEntity(D dto);
    D convertToDTO(E entity);
}
