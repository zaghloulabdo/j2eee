package com.example.servicemaintenance.mapper.maintenance;

import com.example.servicemaintenance.domain.maintenance.Intervention;
import com.example.servicemaintenance.dto.maintenance.InterventionCreateUpdateDto;
import com.example.servicemaintenance.dto.maintenance.InterventionReadDto;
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
        uses = {PartMapper.class}
)
public interface InterventionMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "schedule", ignore = true)
    @Mapping(target = "usedParts", ignore = true)
    Intervention toEntity(InterventionCreateUpdateDto dto);

    @Mapping(target = "scheduleId", source = "schedule.id")
    @Mapping(target = "usedParts", source = "usedParts")
    InterventionReadDto toReadDto(Intervention intervention);

    List<InterventionReadDto> toReadDtoList(List<Intervention> interventions);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "schedule", ignore = true)
    @Mapping(target = "usedParts", ignore = true)
    Intervention partialUpdate(InterventionCreateUpdateDto dto, @MappingTarget Intervention intervention);
}

