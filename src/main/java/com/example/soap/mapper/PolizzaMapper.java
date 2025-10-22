package com.example.soap.mapper;

import com.example.soap.dto.Polizza;
import com.example.soap.entity.PolizzaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PolizzaMapper {

    PolizzaEntity toEntity(Polizza dto);

    Polizza toDto(PolizzaEntity polizza);
}