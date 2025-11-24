package com.example.servicemaintenance.dto.maintenance;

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
public class DowntimeEventReadDto implements Serializable {
    private Long id;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private String reason;
    private Long machineId;
}

