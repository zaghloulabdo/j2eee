package com.example.servicemaintenance.dto.maintenance;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceScheduleReadDto implements Serializable {
    private Long id;
    private LocalDateTime plannedAt;
    private String type;
    private String description;
    private Long machineId;
    private List<InterventionReadDto> interventions;
}

