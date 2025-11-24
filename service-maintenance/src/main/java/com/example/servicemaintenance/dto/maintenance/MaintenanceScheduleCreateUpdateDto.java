package com.example.servicemaintenance.dto.maintenance;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;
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
public class MaintenanceScheduleCreateUpdateDto implements Serializable {
    private LocalDateTime plannedAt;

    @Size(max = 60)
    private String type;

    @Size(max = 255)
    private String description;

    @NotNull(message = "L'ID de la machine est obligatoire")
    private Long machineId;
}

