package com.example.servicemaintenance.mapper.maintenance;

import com.example.servicemaintenance.domain.maintenance.MaintenanceSchedule;
import com.example.servicemaintenance.dto.maintenance.MaintenanceScheduleCreateUpdateDto;
import com.example.servicemaintenance.dto.maintenance.MaintenanceScheduleReadDto;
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
        uses = {InterventionMapper.class}
)
public interface MaintenanceScheduleMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "interventions", ignore = true)
    MaintenanceSchedule toEntity(MaintenanceScheduleCreateUpdateDto dto);

    @Mapping(target = "interventions", source = "interventions")
    MaintenanceScheduleReadDto toReadDto(MaintenanceSchedule schedule);

    List<MaintenanceScheduleReadDto> toReadDtoList(List<MaintenanceSchedule> schedules);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "interventions", ignore = true)
    MaintenanceSchedule partialUpdate(MaintenanceScheduleCreateUpdateDto dto, @MappingTarget MaintenanceSchedule schedule);
}

