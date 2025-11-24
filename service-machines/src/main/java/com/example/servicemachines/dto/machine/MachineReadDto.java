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
public class MachineReadDto implements Serializable {
    private Long id;
    private String code;
    private String name;
    private String status;
    private String location;
    private List<EquipmentReadDto> equipments;
}

