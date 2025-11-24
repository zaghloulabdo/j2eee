package com.example.servicemaintenance.service.maintenance;

import com.example.servicemaintenance.domain.maintenance.DowntimeEvent;
import com.example.servicemaintenance.domain.maintenance.Intervention;
import com.example.servicemaintenance.domain.maintenance.MaintenanceSchedule;
import com.example.servicemaintenance.domain.maintenance.Part;
import java.time.LocalDateTime;
import java.util.List;

public interface MaintenanceService {

    MaintenanceSchedule scheduleMaintenance(MaintenanceSchedule schedule);

    MaintenanceSchedule getSchedule(Long id);

    List<MaintenanceSchedule> getAllSchedules();

    List<MaintenanceSchedule> findSchedulesForMachine(Long machineId);

    List<MaintenanceSchedule> findSchedulesBetween(LocalDateTime start, LocalDateTime end);

    MaintenanceSchedule updateSchedule(Long id, MaintenanceSchedule schedule);

    void deleteSchedule(Long id);

    Intervention recordIntervention(Long scheduleId, Intervention intervention, java.util.Set<Long> partIds);

    Intervention getIntervention(Long id);

    List<Intervention> getInterventionsBySchedule(Long scheduleId);

    Intervention updateIntervention(Long id, Intervention intervention, java.util.Set<Long> partIds);

    void deleteIntervention(Long id);

    Part upsertPart(Part part);

    Part getPart(Long id);

    List<Part> getAllParts();

    Part updatePart(Long id, Part part);

    void deletePart(Long id);

    DowntimeEvent declareDowntime(DowntimeEvent downtimeEvent);

    DowntimeEvent getDowntimeEvent(Long id);

    List<DowntimeEvent> getAllDowntimeEvents();

    List<DowntimeEvent> findDowntimeForMachine(Long machineId);

    List<DowntimeEvent> findDowntimeBetween(LocalDateTime start, LocalDateTime end);

    DowntimeEvent updateDowntimeEvent(Long id, DowntimeEvent downtimeEvent);

    void deleteDowntimeEvent(Long id);
}

