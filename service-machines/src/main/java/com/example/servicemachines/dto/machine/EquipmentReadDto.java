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
public class EquipmentReadDto implements Serializable {
    private Long id;
    private String code;
    private String type;
    private String description;
    private Long machineId;
    private List<SensorReadDto> sensors;
}

