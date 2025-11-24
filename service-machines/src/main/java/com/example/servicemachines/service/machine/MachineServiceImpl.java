package com.example.servicemachines.service.machine;

import com.example.servicemachines.domain.machine.Equipment;
import com.example.servicemachines.domain.machine.EquipmentRepository;
import com.example.servicemachines.domain.machine.Machine;
import com.example.servicemachines.domain.machine.MachineRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class MachineServiceImpl implements MachineService {

    private final MachineRepository machineRepository;
    private final EquipmentRepository equipmentRepository;

    @Override
    public Machine createMachine(Machine machine) {
        machineRepository
                .findByCode(machine.getCode())
                .ifPresent(existing -> {
                    throw new DataIntegrityViolationException(
                            "Machine code already used: " + machine.getCode());
                });
        return machineRepository.save(machine);
    }

    @Override
    public Machine updateMachine(Long id, Machine machine) {
        Machine existing = getMachine(id);
        existing.setName(machine.getName());
        existing.setStatus(machine.getStatus());
        existing.setLocation(machine.getLocation());
        return machineRepository.save(existing);
    }

    @Override
    public void deleteMachine(Long id) {
        machineRepository.delete(getMachine(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Machine getMachine(Long id) {
        return machineRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Machine not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Machine> getAllMachines() {
        return machineRepository.findAll();
    }

    @Override
    public Equipment addEquipment(Long machineId, Equipment equipment) {
        Machine machine = getMachine(machineId);
        equipment.setMachine(machine);
        return equipmentRepository.save(equipment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipment> getEquipments(Long machineId) {
        if (!machineRepository.existsById(machineId)) {
            throw new EntityNotFoundException("Machine not found: " + machineId);
        }
        return equipmentRepository.findByMachineId(machineId);
    }
}

