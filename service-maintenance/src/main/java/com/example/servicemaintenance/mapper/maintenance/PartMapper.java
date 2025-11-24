package com.example.servicemaintenance.mapper.maintenance;

import com.example.servicemaintenance.domain.maintenance.Part;
import com.example.servicemaintenance.dto.maintenance.PartCreateUpdateDto;
import com.example.servicemaintenance.dto.maintenance.PartReadDto;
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
public interface PartMapper {
    @Mapping(target = "id", ignore = true)
    Part toEntity(PartCreateUpdateDto dto);

    PartReadDto toReadDto(Part part);

    List<PartReadDto> toReadDtoList(List<Part> parts);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Part partialUpdate(PartCreateUpdateDto dto, @MappingTarget Part part);
}

