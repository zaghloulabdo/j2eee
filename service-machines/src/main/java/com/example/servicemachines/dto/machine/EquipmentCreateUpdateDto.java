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
public class EquipmentCreateUpdateDto implements Serializable {
    @NotBlank(message = "Le code est obligatoire")
    @Size(max = 50)
    private String code;

    @Size(max = 80)
    private String type;

    @Size(max = 120)
    private String description;

    @NotNull(message = "L'ID de la machine est obligatoire")
    private Long machineId;
}

