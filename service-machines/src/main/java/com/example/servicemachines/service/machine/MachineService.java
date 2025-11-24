package com.example.servicemachines.service.machine;

import com.example.servicemachines.domain.machine.Equipment;
import com.example.servicemachines.domain.machine.Machine;
import java.util.List;

public interface MachineService {

    Machine createMachine(Machine machine);

    Machine updateMachine(Long id, Machine machine);

    void deleteMachine(Long id);

    Machine getMachine(Long id);

    List<Machine> getAllMachines();

    Equipment addEquipment(Long machineId, Equipment equipment);

    List<Equipment> getEquipments(Long machineId);
}

