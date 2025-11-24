package com.example.servicemaintenance.dto.maintenance;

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
public class PartCreateUpdateDto implements Serializable {
    @NotBlank(message = "La référence est obligatoire")
    @Size(max = 60)
    private String reference;

    @Size(max = 120)
    private String designation;

    private Integer quantityAvailable;
}

