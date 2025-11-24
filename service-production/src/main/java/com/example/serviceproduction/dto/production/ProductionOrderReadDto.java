package com.example.serviceproduction.dto.production;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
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
public class ProductionOrderReadDto implements Serializable {
    private Long id;
    private String orderNumber;
    private String productCode;
    private Integer quantity;
    private String status;
    private LocalDateTime scheduledDate;
    private List<ProductionBatchReadDto> batches;
}

