package com.example.servicemachines.dto.machine;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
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
public class SensorCreateUpdateDto implements Serializable {
    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 60)
    private String name;

    @Size(max = 60)
    private String type;

    @Size(max = 20)
    private String unit;

    @NotNull(message = "L'ID de l'équipement est obligatoire")
    private Long equipmentId;
}

