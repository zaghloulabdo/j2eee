package com.example.serviceproduction.domain.production;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductionOutputRepository extends JpaRepository<ProductionOutput, Long> {

    List<ProductionOutput> findByBatchId(Long batchId);

    List<ProductionOutput> findByRecordedAtBetween(LocalDateTime start, LocalDateTime end);
}

