package com.example.servicemaintenance.feign;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO pour recevoir les informations de machine depuis service-machines
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MachineInfoDto implements Serializable {
    private Long id;
    private String code;
    private String name;
    private String status;
    private String location;
}

