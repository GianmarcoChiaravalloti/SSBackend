package com.myecommerce.ssbackend.Support.Mapper;

import com.myecommerce.ssbackend.Entity.Squadra;
import com.myecommerce.ssbackend.Support.DTO.SquadraDto;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface SquadraMapper {

    Squadra toEntity(SquadraDto squadraDto);

    SquadraDto toDto(Squadra squadra);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Squadra partialUpdate(SquadraDto squadraDto, @MappingTarget Squadra squadra);

}//SquadraMapper