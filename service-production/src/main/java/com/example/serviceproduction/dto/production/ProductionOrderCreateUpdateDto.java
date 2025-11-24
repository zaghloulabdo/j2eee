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
public class ProductionOrderCreateUpdateDto implements Serializable {
    @NotBlank(message = "Le numéro de commande est obligatoire")
    @Size(max = 50)
    private String orderNumber;

    @NotBlank(message = "Le code produit est obligatoire")
    @Size(max = 120)
    private String productCode;

    @NotNull(message = "La quantité est obligatoire")
    private Integer quantity;

    @Size(max = 40)
    private String status;

    private LocalDateTime scheduledDate;
}

