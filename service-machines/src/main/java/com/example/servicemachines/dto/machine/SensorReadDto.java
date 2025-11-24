package com.example.servicemachines.dto.machine;

import java.io.Serializable;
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
public class SensorReadDto implements Serializable {
    private Long id;
    private String name;
    private String type;
    private String unit;
    private Long equipmentId;
    private List<ParameterReadDto> parameters;
}

