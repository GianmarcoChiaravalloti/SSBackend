package com.myecommerce.ssbackend.Support.Mapper;

import com.myecommerce.ssbackend.Entity.Stockmaglia;
import com.myecommerce.ssbackend.Support.DTO.StockmagliaDto;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface StockmagliaMapper {

    Stockmaglia toEntity(StockmagliaDto stockmagliaDto);

    StockmagliaDto toDto(Stockmaglia stockmaglia);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Stockmaglia partialUpdate(StockmagliaDto stockmagliaDto, @MappingTarget Stockmaglia stockmaglia);

}//StockmagliaMapper