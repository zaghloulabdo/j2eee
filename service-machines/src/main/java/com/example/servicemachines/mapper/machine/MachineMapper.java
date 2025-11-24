package com.example.servicemachines.mapper.machine;

import com.example.servicemachines.domain.machine.Machine;
import com.example.servicemachines.dto.machine.MachineCreateUpdateDto;
import com.example.servicemachines.dto.machine.MachineReadDto;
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
        uses = {EquipmentMapper.class}
)
public interface MachineMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "equipments", ignore = true)
    Machine toEntity(MachineCreateUpdateDto dto);

    MachineReadDto toReadDto(Machine machine);

    List<MachineReadDto> toReadDtoList(List<Machine> machines);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "equipments", ignore = true)
    Machine partialUpdate(MachineCreateUpdateDto dto, @MappingTarget Machine machine);
}

