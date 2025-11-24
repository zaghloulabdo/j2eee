package com.example.servicemachines.controller;

import com.example.servicemachines.dto.machine.EquipmentReadDto;
import com.example.servicemachines.dto.machine.MachineCreateUpdateDto;
import com.example.servicemachines.dto.machine.MachineReadDto;
import com.example.servicemachines.mapper.machine.EquipmentMapper;
import com.example.servicemachines.mapper.machine.MachineMapper;
import com.example.servicemachines.service.machine.MachineService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/machines")
@RequiredArgsConstructor
public class MachineController {

    private final MachineService machineService;
    private final MachineMapper machineMapper;
    private final EquipmentMapper equipmentMapper;

    @GetMapping
    public ResponseEntity<List<MachineReadDto>> getAllMachines() {
        List<com.example.servicemachines.domain.machine.Machine> machines = machineService.getAllMachines();
        return ResponseEntity.ok(machineMapper.toReadDtoList(machines));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MachineReadDto> getMachineById(@PathVariable Long id) {
        com.example.servicemachines.domain.machine.Machine machine = machineService.getMachine(id);
        return ResponseEntity.ok(machineMapper.toReadDto(machine));
    }

    @PostMapping
    public ResponseEntity<MachineReadDto> createMachine(@Valid @RequestBody MachineCreateUpdateDto machineDto) {
        com.example.servicemachines.domain.machine.Machine machine = machineMapper.toEntity(machineDto);
        com.example.servicemachines.domain.machine.Machine createdMachine = machineService.createMachine(machine);
        return new ResponseEntity<>(machineMapper.toReadDto(createdMachine), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MachineReadDto> updateMachine(@PathVariable Long id, @Valid @RequestBody MachineCreateUpdateDto machineDto) {
        com.example.servicemachines.domain.machine.Machine existingMachine = machineService.getMachine(id);
        machineMapper.partialUpdate(machineDto, existingMachine);
        com.example.servicemachines.domain.machine.Machine updatedMachine = machineService.updateMachine(id, existingMachine);
        return ResponseEntity.ok(machineMapper.toReadDto(updatedMachine));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMachine(@PathVariable Long id) {
        machineService.deleteMachine(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{machineId}/equipments")
    public ResponseEntity<EquipmentReadDto> addEquipment(@PathVariable Long machineId, @Valid @RequestBody com.example.servicemachines.dto.machine.EquipmentCreateUpdateDto equipmentDto) {
        com.example.servicemachines.domain.machine.Equipment equipment = equipmentMapper.toEntity(equipmentDto);
        com.example.servicemachines.domain.machine.Equipment createdEquipment = machineService.addEquipment(machineId, equipment);
        return new ResponseEntity<>(equipmentMapper.toReadDto(createdEquipment), HttpStatus.CREATED);
    }

    @GetMapping("/{machineId}/equipments")
    public ResponseEntity<List<EquipmentReadDto>> listEquipments(@PathVariable Long machineId) {
        List<com.example.servicemachines.domain.machine.Equipment> equipments = machineService.getEquipments(machineId);
        return ResponseEntity.ok(equipmentMapper.toReadDtoList(equipments));
    }
}

