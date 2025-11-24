package com.example.serviceproduction.mapper.production;

import com.example.serviceproduction.domain.production.ProductionBatch;
import com.example.serviceproduction.dto.production.ProductionBatchCreateUpdateDto;
import com.example.serviceproduction.dto.production.ProductionBatchReadDto;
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
        uses = {ProductionOutputMapper.class, QualityCheckMapper.class}
)
public interface ProductionBatchMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "outputs", ignore = true)
    @Mapping(target = "qualityChecks", ignore = true)
    ProductionBatch toEntity(ProductionBatchCreateUpdateDto dto);

    @Mapping(target = "orderId", source = "order.id")
    @Mapping(target = "outputs", source = "outputs")
    @Mapping(target = "qualityChecks", source = "qualityChecks")
    ProductionBatchReadDto toReadDto(ProductionBatch batch);

    List<ProductionBatchReadDto> toReadDtoList(List<ProductionBatch> batches);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "outputs", ignore = true)
    @Mapping(target = "qualityChecks", ignore = true)
    ProductionBatch partialUpdate(ProductionBatchCreateUpdateDto dto, @MappingTarget ProductionBatch batch);
}

