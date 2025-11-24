package com.example.servicemaintenance.dto.maintenance;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class InterventionCreateUpdateDto implements Serializable {
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;

    @Size(max = 60)
    private String status;

    @Size(max = 255)
    private String description;

    @NotNull(message = "L'ID du planning est obligatoire")
    private Long scheduleId;

    @JsonSetter(nulls = Nulls.AS_EMPTY)
    private Set<Long> partIds;
}

