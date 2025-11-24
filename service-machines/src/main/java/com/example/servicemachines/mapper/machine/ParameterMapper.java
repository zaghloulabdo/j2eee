package com.example.servicemachines.mapper.machine;

import com.example.servicemachines.domain.machine.Parameter;
import com.example.servicemachines.dto.machine.ParameterCreateUpdateDto;
import com.example.servicemachines.dto.machine.ParameterReadDto;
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
public interface ParameterMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sensor", ignore = true)
    Parameter toEntity(ParameterCreateUpdateDto dto);

    @Mapping(target = "sensorId", source = "sensor.id")
    ParameterReadDto toReadDto(Parameter parameter);

    List<ParameterReadDto> toReadDtoList(List<Parameter> parameters);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "sensor", ignore = true)
    Parameter partialUpdate(ParameterCreateUpdateDto dto, @MappingTarget Parameter parameter);
}

