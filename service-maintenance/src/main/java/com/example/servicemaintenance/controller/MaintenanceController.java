package com.example.servicemaintenance.controller;

import com.example.servicemaintenance.dto.maintenance.DowntimeEventCreateUpdateDto;
import com.example.servicemaintenance.dto.maintenance.DowntimeEventReadDto;
import com.example.servicemaintenance.dto.maintenance.InterventionCreateUpdateDto;
import com.example.servicemaintenance.dto.maintenance.InterventionReadDto;
import com.example.servicemaintenance.dto.maintenance.MaintenanceScheduleCreateUpdateDto;
import com.example.servicemaintenance.dto.maintenance.MaintenanceScheduleReadDto;
import com.example.servicemaintenance.dto.maintenance.PartCreateUpdateDto;
import com.example.servicemaintenance.dto.maintenance.PartReadDto;
import com.example.servicemaintenance.mapper.maintenance.DowntimeEventMapper;
import com.example.servicemaintenance.mapper.maintenance.InterventionMapper;
import com.example.servicemaintenance.mapper.maintenance.MaintenanceScheduleMapper;
import com.example.servicemaintenance.mapper.maintenance.PartMapper;
import com.example.servicemaintenance.service.maintenance.MaintenanceService;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/maintenance")
@RequiredArgsConstructor
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final MaintenanceScheduleMapper scheduleMapper;
    private final InterventionMapper interventionMapper;
    private final PartMapper partMapper;
    private final DowntimeEventMapper downtimeEventMapper;

    // Maintenance Schedules
    @PostMapping("/schedules")
    public ResponseEntity<MaintenanceScheduleReadDto> schedule(@Valid @RequestBody MaintenanceScheduleCreateUpdateDto dto) {
        var schedule = scheduleMapper.toEntity(dto);
        var created = maintenanceService.scheduleMaintenance(schedule);
        return new ResponseEntity<>(scheduleMapper.toReadDto(created), HttpStatus.CREATED);
    }

    @GetMapping("/schedules")
    public ResponseEntity<List<MaintenanceScheduleReadDto>> getAllSchedules() {
        var schedules = maintenanceService.getAllSchedules();
        return ResponseEntity.ok(scheduleMapper.toReadDtoList(schedules));
    }

    @GetMapping("/schedules/{id}")
    public ResponseEntity<MaintenanceScheduleReadDto> getSchedule(@PathVariable Long id) {
        var schedule = maintenanceService.getSchedule(id);
        return ResponseEntity.ok(scheduleMapper.toReadDto(schedule));
    }

    @PutMapping("/schedules/{id}")
    public ResponseEntity<MaintenanceScheduleReadDto> updateSchedule(
            @PathVariable Long id, @Valid @RequestBody MaintenanceScheduleCreateUpdateDto dto) {
        var existing = maintenanceService.getSchedule(id);
        scheduleMapper.partialUpdate(dto, existing);
        var updated = maintenanceService.updateSchedule(id, existing);
        return ResponseEntity.ok(scheduleMapper.toReadDto(updated));
    }

    @DeleteMapping("/schedules/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        maintenanceService.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/schedules/machine/{machineId}")
    public ResponseEntity<List<MaintenanceScheduleReadDto>> byMachine(@PathVariable Long machineId) {
        var schedules = maintenanceService.findSchedulesForMachine(machineId);
        return ResponseEntity.ok(scheduleMapper.toReadDtoList(schedules));
    }

    @GetMapping("/schedules/between")
    public ResponseEntity<List<MaintenanceScheduleReadDto>> between(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        var schedules = maintenanceService.findSchedulesBetween(start, end);
        return ResponseEntity.ok(scheduleMapper.toReadDtoList(schedules));
    }

    // Interventions
    @PostMapping("/schedules/{scheduleId}/interventions")
    public ResponseEntity<InterventionReadDto> recordIntervention(
            @PathVariable Long scheduleId, @Valid @RequestBody InterventionCreateUpdateDto dto) {
        var intervention = interventionMapper.toEntity(dto);
        var created = maintenanceService.recordIntervention(scheduleId, intervention, dto.getPartIds());
        return new ResponseEntity<>(interventionMapper.toReadDto(created), HttpStatus.CREATED);
    }

    @GetMapping("/interventions/{id}")
    public ResponseEntity<InterventionReadDto> getIntervention(@PathVariable Long id) {
        var intervention = maintenanceService.getIntervention(id);
        return ResponseEntity.ok(interventionMapper.toReadDto(intervention));
    }

    @GetMapping("/schedules/{scheduleId}/interventions")
    public ResponseEntity<List<InterventionReadDto>> getInterventionsBySchedule(@PathVariable Long scheduleId) {
        var interventions = maintenanceService.getInterventionsBySchedule(scheduleId);
        return ResponseEntity.ok(interventionMapper.toReadDtoList(interventions));
    }

    @PutMapping("/interventions/{id}")
    public ResponseEntity<InterventionReadDto> updateIntervention(
            @PathVariable Long id, @Valid @RequestBody InterventionCreateUpdateDto dto) {
        var existing = maintenanceService.getIntervention(id);
        interventionMapper.partialUpdate(dto, existing);
        var updated = maintenanceService.updateIntervention(id, existing, dto.getPartIds());
        return ResponseEntity.ok(interventionMapper.toReadDto(updated));
    }

    @DeleteMapping("/interventions/{id}")
    public ResponseEntity<Void> deleteIntervention(@PathVariable Long id) {
        maintenanceService.deleteIntervention(id);
        return ResponseEntity.noContent().build();
    }

    // Parts
    @PostMapping("/parts")
    public ResponseEntity<PartReadDto> upsertPart(@Valid @RequestBody PartCreateUpdateDto dto) {
        var part = partMapper.toEntity(dto);
        var created = maintenanceService.upsertPart(part);
        return new ResponseEntity<>(partMapper.toReadDto(created), HttpStatus.CREATED);
    }

    @GetMapping("/parts")
    public ResponseEntity<List<PartReadDto>> getAllParts() {
        var parts = maintenanceService.getAllParts();
        return ResponseEntity.ok(partMapper.toReadDtoList(parts));
    }

    @GetMapping("/parts/{id}")
    public ResponseEntity<PartReadDto> getPart(@PathVariable Long id) {
        var part = maintenanceService.getPart(id);
        return ResponseEntity.ok(partMapper.toReadDto(part));
    }

    @PutMapping("/parts/{id}")
    public ResponseEntity<PartReadDto> updatePart(
            @PathVariable Long id, @Valid @RequestBody PartCreateUpdateDto dto) {
        var existing = maintenanceService.getPart(id);
        partMapper.partialUpdate(dto, existing);
        var updated = maintenanceService.updatePart(id, existing);
        return ResponseEntity.ok(partMapper.toReadDto(updated));
    }

    @DeleteMapping("/parts/{id}")
    public ResponseEntity<Void> deletePart(@PathVariable Long id) {
        maintenanceService.deletePart(id);
        return ResponseEntity.noContent().build();
    }

    // Downtime Events
    @PostMapping("/downtime")
    public ResponseEntity<DowntimeEventReadDto> declareDowntime(@Valid @RequestBody DowntimeEventCreateUpdateDto dto) {
        var downtimeEvent = downtimeEventMapper.toEntity(dto);
        var created = maintenanceService.declareDowntime(downtimeEvent);
        return new ResponseEntity<>(downtimeEventMapper.toReadDto(created), HttpStatus.CREATED);
    }

    @GetMapping("/downtime")
    public ResponseEntity<List<DowntimeEventReadDto>> getAllDowntimeEvents() {
        var events = maintenanceService.getAllDowntimeEvents();
        return ResponseEntity.ok(downtimeEventMapper.toReadDtoList(events));
    }

    @GetMapping("/downtime/{id}")
    public ResponseEntity<DowntimeEventReadDto> getDowntimeEvent(@PathVariable Long id) {
        var event = maintenanceService.getDowntimeEvent(id);
        return ResponseEntity.ok(downtimeEventMapper.toReadDto(event));
    }

    @PutMapping("/downtime/{id}")
    public ResponseEntity<DowntimeEventReadDto> updateDowntimeEvent(
            @PathVariable Long id, @Valid @RequestBody DowntimeEventCreateUpdateDto dto) {
        var existing = maintenanceService.getDowntimeEvent(id);
        downtimeEventMapper.partialUpdate(dto, existing);
        var updated = maintenanceService.updateDowntimeEvent(id, existing);
        return ResponseEntity.ok(downtimeEventMapper.toReadDto(updated));
    }

    @DeleteMapping("/downtime/{id}")
    public ResponseEntity<Void> deleteDowntimeEvent(@PathVariable Long id) {
        maintenanceService.deleteDowntimeEvent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/downtime/machine/{machineId}")
    public ResponseEntity<List<DowntimeEventReadDto>> downtimeForMachine(@PathVariable Long machineId) {
        var events = maintenanceService.findDowntimeForMachine(machineId);
        return ResponseEntity.ok(downtimeEventMapper.toReadDtoList(events));
    }

    @GetMapping("/downtime/between")
    public ResponseEntity<List<DowntimeEventReadDto>> downtimeBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        var events = maintenanceService.findDowntimeBetween(start, end);
        return ResponseEntity.ok(downtimeEventMapper.toReadDtoList(events));
    }
}

