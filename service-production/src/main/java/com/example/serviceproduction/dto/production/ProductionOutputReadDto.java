package com.example.serviceproduction.dto.production;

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
public class ProductionOutputReadDto implements Serializable {
    private Long id;
    private Integer quantity;
    private LocalDateTime recordedAt;
    private String unit;
    private Long batchId;
}

