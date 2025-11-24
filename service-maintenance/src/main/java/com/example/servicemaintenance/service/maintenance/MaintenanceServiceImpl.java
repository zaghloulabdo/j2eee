package com.example.servicemaintenance.service.maintenance;

import com.example.servicemaintenance.domain.maintenance.DowntimeEvent;
import com.example.servicemaintenance.domain.maintenance.DowntimeEventRepository;
import com.example.servicemaintenance.domain.maintenance.Intervention;
import com.example.servicemaintenance.domain.maintenance.InterventionRepository;
import com.example.servicemaintenance.domain.maintenance.MaintenanceSchedule;
import com.example.servicemaintenance.domain.maintenance.MaintenanceScheduleRepository;
import com.example.servicemaintenance.domain.maintenance.Part;
import com.example.servicemaintenance.domain.maintenance.PartRepository;
import com.example.servicemaintenance.feign.MachineServiceClient;
import com.example.servicemaintenance.feign.MachineInfoDto;
import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class MaintenanceServiceImpl implements MaintenanceService {

    private final MaintenanceScheduleRepository scheduleRepository;
    private final InterventionRepository interventionRepository;
    private final PartRepository partRepository;
    private final DowntimeEventRepository downtimeEventRepository;
    private final MachineServiceClient machineServiceClient;

    @Override
    public MaintenanceSchedule scheduleMaintenance(MaintenanceSchedule schedule) {
        // Vérifier que la machine existe via OpenFeign
        validateMachineExists(schedule.getMachineId());
        log.info("Creating maintenance schedule for machine ID: {}", schedule.getMachineId());
        return scheduleRepository.save(schedule);
    }

    @Override
    @Transactional(readOnly = true)
    public MaintenanceSchedule getSchedule(Long id) {
        return scheduleRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Maintenance schedule not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceSchedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceSchedule> findSchedulesForMachine(Long machineId) {
        return scheduleRepository.findByMachineId(machineId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceSchedule> findSchedulesBetween(LocalDateTime start, LocalDateTime end) {
        return scheduleRepository.findByPlannedAtBetween(start, end);
    }

    @Override
    public MaintenanceSchedule updateSchedule(Long id, MaintenanceSchedule schedule) {
        MaintenanceSchedule existing = getSchedule(id);
        // Vérifier que la nouvelle machine existe si elle a changé
        if (!existing.getMachineId().equals(schedule.getMachineId())) {
            validateMachineExists(schedule.getMachineId());
        }
        existing.setPlannedAt(schedule.getPlannedAt());
        existing.setType(schedule.getType());
        existing.setDescription(schedule.getDescription());
        existing.setMachineId(schedule.getMachineId());
        return scheduleRepository.save(existing);
    }

    @Override
    public void deleteSchedule(Long id) {
        scheduleRepository.delete(getSchedule(id));
    }

    @Override
    public Intervention recordIntervention(Long scheduleId, Intervention intervention, Set<Long> partIds) {
        MaintenanceSchedule schedule = getSchedule(scheduleId);
        intervention.setSchedule(schedule);
        
        if (partIds != null && !partIds.isEmpty()) {
            Set<Part> parts = new HashSet<>();
            for (Long partId : partIds) {
                Part part = partRepository
                        .findById(partId)
                        .orElseThrow(() -> new EntityNotFoundException("Part not found: " + partId));
                parts.add(part);
            }
            intervention.setUsedParts(parts);
        }
        
        return interventionRepository.save(intervention);
    }

    @Override
    @Transactional(readOnly = true)
    public Intervention getIntervention(Long id) {
        return interventionRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Intervention not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Intervention> getInterventionsBySchedule(Long scheduleId) {
        return interventionRepository.findByScheduleId(scheduleId);
    }

    @Override
    public Intervention updateIntervention(Long id, Intervention intervention, Set<Long> partIds) {
        Intervention existing = getIntervention(id);
        existing.setStartedAt(intervention.getStartedAt());
        existing.setFinishedAt(intervention.getFinishedAt());
        existing.setStatus(intervention.getStatus());
        existing.setDescription(intervention.getDescription());
        
        if (partIds != null) {
            Set<Part> parts = new HashSet<>();
            for (Long partId : partIds) {
                Part part = partRepository
                        .findById(partId)
                        .orElseThrow(() -> new EntityNotFoundException("Part not found: " + partId));
                parts.add(part);
            }
            existing.setUsedParts(parts);
        }
        
        return interventionRepository.save(existing);
    }

    @Override
    public void deleteIntervention(Long id) {
        interventionRepository.delete(getIntervention(id));
    }

    @Override
    public Part upsertPart(Part part) {
        return partRepository
                .findByReference(part.getReference())
                .map(existing -> {
                    existing.setDesignation(part.getDesignation());
                    existing.setQuantityAvailable(part.getQuantityAvailable());
                    return partRepository.save(existing);
                })
                .orElseGet(() -> partRepository.save(part));
    }

    @Override
    @Transactional(readOnly = true)
    public Part getPart(Long id) {
        return partRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Part not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Part> getAllParts() {
        return partRepository.findAll();
    }

    @Override
    public Part updatePart(Long id, Part part) {
        Part existing = getPart(id);
        existing.setDesignation(part.getDesignation());
        existing.setQuantityAvailable(part.getQuantityAvailable());
        return partRepository.save(existing);
    }

    @Override
    public void deletePart(Long id) {
        partRepository.delete(getPart(id));
    }

    @Override
    public DowntimeEvent declareDowntime(DowntimeEvent downtimeEvent) {
        // Vérifier que la machine existe via OpenFeign
        validateMachineExists(downtimeEvent.getMachineId());
        log.info("Declaring downtime event for machine ID: {}", downtimeEvent.getMachineId());
        return downtimeEventRepository.save(downtimeEvent);
    }

    @Override
    @Transactional(readOnly = true)
    public DowntimeEvent getDowntimeEvent(Long id) {
        return downtimeEventRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Downtime event not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DowntimeEvent> getAllDowntimeEvents() {
        return downtimeEventRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DowntimeEvent> findDowntimeForMachine(Long machineId) {
        return downtimeEventRepository.findByMachineId(machineId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DowntimeEvent> findDowntimeBetween(LocalDateTime start, LocalDateTime end) {
        return downtimeEventRepository.findByStartedAtBetween(start, end);
    }

    @Override
    public DowntimeEvent updateDowntimeEvent(Long id, DowntimeEvent downtimeEvent) {
        DowntimeEvent existing = getDowntimeEvent(id);
        // Vérifier que la nouvelle machine existe si elle a changé
        if (!existing.getMachineId().equals(downtimeEvent.getMachineId())) {
            validateMachineExists(downtimeEvent.getMachineId());
        }
        existing.setStartedAt(downtimeEvent.getStartedAt());
        existing.setEndedAt(downtimeEvent.getEndedAt());
        existing.setReason(downtimeEvent.getReason());
        existing.setMachineId(downtimeEvent.getMachineId());
        return downtimeEventRepository.save(existing);
    }

    /**
     * Valide l'existence d'une machine en appelant le service-machines via OpenFeign
     * @param machineId L'ID de la machine à valider
     * @throws ResponseStatusException si la machine n'existe pas
     */
    private void validateMachineExists(Long machineId) {
        try {
            ResponseEntity<MachineInfoDto> response = machineServiceClient.getMachineById(machineId);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                log.debug("Machine {} validated successfully: {}", machineId, response.getBody().getName());
            } else {
                throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Machine not found with ID: " + machineId
                );
            }
        } catch (Exception e) {
            log.error("Error validating machine {}: {}", machineId, e.getMessage());
            throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Unable to validate machine. Service-machines may be unavailable: " + e.getMessage()
            );
        }
    }

    @Override
    public void deleteDowntimeEvent(Long id) {
        downtimeEventRepository.delete(getDowntimeEvent(id));
    }
}

