package com.example.serviceproduction.dto.production;

import jakarta.validation.constraints.NotBlank;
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
public class QualityCheckCreateUpdateDto implements Serializable {
    @NotBlank(message = "La métrique est obligatoire")
    @Size(max = 80)
    private String metric;

    private Double measuredValue;

    @Size(max = 30)
    private String status;

    private LocalDateTime checkedAt;

    @NotNull(message = "L'ID du lot est obligatoire")
    private Long batchId;
}

