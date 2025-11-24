package com.example.serviceproduction.mapper.production;

import com.example.serviceproduction.domain.production.ProductionOrder;
import com.example.serviceproduction.dto.production.ProductionOrderCreateUpdateDto;
import com.example.serviceproduction.dto.production.ProductionOrderReadDto;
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
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {ProductionBatchMapper.class}
)
public interface ProductionOrderMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "batches", ignore = true)
    ProductionOrder toEntity(ProductionOrderCreateUpdateDto dto);

    @Mapping(target = "batches", source = "batches")
    ProductionOrderReadDto toReadDto(ProductionOrder order);

    List<ProductionOrderReadDto> toReadDtoList(List<ProductionOrder> orders);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "batches", ignore = true)
    ProductionOrder partialUpdate(ProductionOrderCreateUpdateDto dto, @MappingTarget ProductionOrder order);
}

