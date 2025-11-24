package com.example.servicemachines.dto.machine;

import jakarta.validation.constraints.NotBlank;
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
public class MachineCreateUpdateDto implements Serializable {
    @NotBlank(message = "Le code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 120)
    private String name;

    @Size(max = 50)
    private String status;

    @Size(max = 120)
    private String location;
}

