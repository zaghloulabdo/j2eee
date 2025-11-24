package com.example.servicemaintenance.domain.maintenance;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaintenanceScheduleRepository extends JpaRepository<MaintenanceSchedule, Long> {

    List<MaintenanceSchedule> findByMachineId(Long machineId);

    List<MaintenanceSchedule> findByPlannedAtBetween(LocalDateTime start, LocalDateTime end);
}

