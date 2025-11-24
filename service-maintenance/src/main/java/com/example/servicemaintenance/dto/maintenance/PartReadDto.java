package com.example.servicemaintenance.dto.maintenance;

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
public class PartReadDto implements Serializable {
    private Long id;
    private String reference;
    private String designation;
    private Integer quantityAvailable;
}

