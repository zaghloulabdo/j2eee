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
public class ProductionBatchReadDto implements Serializable {
    private Long id;
    private String batchNumber;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long orderId;
    private List<ProductionOutputReadDto> outputs;
    private List<QualityCheckReadDto> qualityChecks;
}

