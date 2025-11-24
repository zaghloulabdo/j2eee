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
public class ProductionBatchCreateUpdateDto implements Serializable {
    @NotBlank(message = "Le numéro de lot est obligatoire")
    @Size(max = 50)
    private String batchNumber;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @NotNull(message = "L'ID de la commande est obligatoire")
    private Long orderId;
}

