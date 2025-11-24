package com.example.servicemachines.dto.machine;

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
public class ParameterReadDto implements Serializable {
    private Long id;
    private String name;
    private String value;
    private Long sensorId;
}

