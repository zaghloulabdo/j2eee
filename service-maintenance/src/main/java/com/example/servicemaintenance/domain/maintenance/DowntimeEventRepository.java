package com.example.servicemaintenance.domain.maintenance;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DowntimeEventRepository extends JpaRepository<DowntimeEvent, Long> {

    List<DowntimeEvent> findByMachineId(Long machineId);

    List<DowntimeEvent> findByStartedAtBetween(LocalDateTime start, LocalDateTime end);
}

