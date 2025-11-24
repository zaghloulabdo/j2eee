package com.example.serviceproduction.domain.production;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductionBatchRepository extends JpaRepository<ProductionBatch, Long> {

    List<ProductionBatch> findByOrderId(Long orderId);

    Optional<ProductionBatch> findByBatchNumber(String batchNumber);
}

