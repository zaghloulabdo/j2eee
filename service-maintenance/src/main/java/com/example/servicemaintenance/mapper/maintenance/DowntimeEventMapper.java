package com.example.servicemaintenance.mapper.maintenance;

import com.example.servicemaintenance.domain.maintenance.DowntimeEvent;
import com.example.servicemaintenance.dto.maintenance.DowntimeEventCreateUpdateDto;
import com.example.servicemaintenance.dto.maintenance.DowntimeEventReadDto;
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
public interface DowntimeEventMapper {
    @Mapping(target = "id", ignore = true)
    DowntimeEvent toEntity(DowntimeEventCreateUpdateDto dto);

    DowntimeEventReadDto toReadDto(DowntimeEvent downtimeEvent);

    List<DowntimeEventReadDto> toReadDtoList(List<DowntimeEvent> downtimeEvents);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    DowntimeEvent partialUpdate(DowntimeEventCreateUpdateDto dto, @MappingTarget DowntimeEvent downtimeEvent);
}

