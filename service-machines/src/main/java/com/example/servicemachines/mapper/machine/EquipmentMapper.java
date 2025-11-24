package com.example.servicemachines.mapper.machine;

import com.example.servicemachines.domain.machine.Equipment;
import com.example.servicemachines.dto.machine.EquipmentCreateUpdateDto;
import com.example.servicemachines.dto.machine.EquipmentReadDto;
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
        uses = {SensorMapper.class}
)
public interface EquipmentMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "machine", ignore = true)
    @Mapping(target = "sensors", ignore = true)
    Equipment toEntity(EquipmentCreateUpdateDto dto);

    @Mapping(target = "machineId", source = "machine.id")
    @Mapping(target = "sensors", source = "sensors")
    EquipmentReadDto toReadDto(Equipment equipment);

    List<EquipmentReadDto> toReadDtoList(List<Equipment> equipments);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "machine", ignore = true)
    @Mapping(target = "sensors", ignore = true)
    Equipment partialUpdate(EquipmentCreateUpdateDto dto, @MappingTarget Equipment equipment);
}

