package com.example.servicemachines.mapper.machine;

import com.example.servicemachines.domain.machine.Sensor;
import com.example.servicemachines.dto.machine.SensorCreateUpdateDto;
import com.example.servicemachines.dto.machine.SensorReadDto;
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
        uses = {ParameterMapper.class}
)
public interface SensorMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "equipment", ignore = true)
    @Mapping(target = "parameters", ignore = true)
    Sensor toEntity(SensorCreateUpdateDto dto);

    @Mapping(target = "equipmentId", source = "equipment.id")
    @Mapping(target = "parameters", source = "parameters")
    SensorReadDto toReadDto(Sensor sensor);

    List<SensorReadDto> toReadDtoList(List<Sensor> sensors);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "equipment", ignore = true)
    @Mapping(target = "parameters", ignore = true)
    Sensor partialUpdate(SensorCreateUpdateDto dto, @MappingTarget Sensor sensor);
}

