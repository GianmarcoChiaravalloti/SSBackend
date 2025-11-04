package com.myecommerce.ssbackend.Support.Mapper;

import com.myecommerce.ssbackend.Entity.Maglia;
import com.myecommerce.ssbackend.Support.DTO.MagliaDto;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface MagliaMapper {

    Maglia toEntity(MagliaDto magliaDto);

    MagliaDto toDto(Maglia maglia);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Maglia partialUpdate(MagliaDto magliaDto, @MappingTarget Maglia maglia);

}//MagliaMapper