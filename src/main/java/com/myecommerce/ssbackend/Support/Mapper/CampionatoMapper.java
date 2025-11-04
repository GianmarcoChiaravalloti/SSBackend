package com.myecommerce.ssbackend.Support.Mapper;

import com.myecommerce.ssbackend.Entity.Campionato;
import com.myecommerce.ssbackend.Support.DTO.CampionatoDto;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface CampionatoMapper {

    Campionato toEntity(CampionatoDto campionatoDto);

    CampionatoDto toDto(Campionato campionato);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Campionato partialUpdate(CampionatoDto campionatoDto, @MappingTarget Campionato campionato);

}//CampionatoMapper