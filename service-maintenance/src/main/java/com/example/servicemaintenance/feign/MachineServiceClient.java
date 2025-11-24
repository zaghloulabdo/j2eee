package com.example.servicemaintenance.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign Client pour communiquer avec le service-machines
 */
@FeignClient(name = "service-machines", path = "/api/machines")
public interface MachineServiceClient {

    /**
     * Vérifie si une machine existe par son ID
     * @param id L'ID de la machine
     * @return ResponseEntity avec les informations de la machine si elle existe
     */
    @GetMapping("/{id}")
    ResponseEntity<MachineInfoDto> getMachineById(@PathVariable Long id);
}

