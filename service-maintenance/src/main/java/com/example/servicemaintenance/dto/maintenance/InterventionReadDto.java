package com.example.servicemaintenance.dto.maintenance;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;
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
public class InterventionReadDto implements Serializable {
    private Long id;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
    private String status;
    private String description;
    private Long scheduleId;
    private Set<PartReadDto> usedParts;
}

