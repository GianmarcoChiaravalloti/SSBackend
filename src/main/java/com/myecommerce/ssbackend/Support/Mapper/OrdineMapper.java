package com.myecommerce.ssbackend.Support.Mapper;

import com.myecommerce.ssbackend.Entity.Ordine;
import com.myecommerce.ssbackend.Support.DTO.OrdineDto;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrdineMapper {
    Ordine toEntity(OrdineDto ordineDto);

    OrdineDto toDto(Ordine ordine);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Ordine partialUpdate(OrdineDto ordineDto, @MappingTarget Ordine ordine);
}//OrdineMapper