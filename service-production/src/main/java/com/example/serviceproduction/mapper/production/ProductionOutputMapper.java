package com.example.serviceproduction.mapper.production;

import com.example.serviceproduction.domain.production.ProductionOutput;
import com.example.serviceproduction.dto.production.ProductionOutputCreateUpdateDto;
import com.example.serviceproduction.dto.production.ProductionOutputReadDto;
import java.util.List;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING
)
public interface ProductionOutputMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "batch", ignore = true)
    ProductionOutput toEntity(ProductionOutputCreateUpdateDto dto);

    @Mapping(target = "batchId", source = "batch.id")
    ProductionOutputReadDto toReadDto(ProductionOutput output);

    List<ProductionOutputReadDto> toReadDtoList(List<ProductionOutput> outputs);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "batch", ignore = true)
    ProductionOutput partialUpdate(ProductionOutputCreateUpdateDto dto, @MappingTarget ProductionOutput output);
}

