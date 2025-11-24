package com.example.serviceproduction.mapper.production;

import com.example.serviceproduction.domain.production.QualityCheck;
import com.example.serviceproduction.dto.production.QualityCheckCreateUpdateDto;
import com.example.serviceproduction.dto.production.QualityCheckReadDto;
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
public interface QualityCheckMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "batch", ignore = true)
    QualityCheck toEntity(QualityCheckCreateUpdateDto dto);

    @Mapping(target = "batchId", source = "batch.id")
    QualityCheckReadDto toReadDto(QualityCheck qualityCheck);

    List<QualityCheckReadDto> toReadDtoList(List<QualityCheck> qualityChecks);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "batch", ignore = true)
    QualityCheck partialUpdate(QualityCheckCreateUpdateDto dto, @MappingTarget QualityCheck qualityCheck);
}

