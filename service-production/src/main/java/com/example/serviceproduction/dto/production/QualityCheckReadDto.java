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
public class QualityCheckReadDto implements Serializable {
    private Long id;
    private String metric;
    private Double measuredValue;
    private String status;
    private LocalDateTime checkedAt;
    private Long batchId;
}

