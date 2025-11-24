package com.example.serviceproduction.dto.production;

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
public class ProductionOutputCreateUpdateDto implements Serializable {
    private Integer quantity;

    private LocalDateTime recordedAt;

    @Size(max = 20)
    private String unit;

    @NotNull(message = "L'ID du lot est obligatoire")
    private Long batchId;
}

