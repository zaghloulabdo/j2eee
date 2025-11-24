package com.example.serviceproduction.service.production;

import com.example.serviceproduction.domain.production.ProductionBatch;
import com.example.serviceproduction.domain.production.ProductionOrder;
import com.example.serviceproduction.domain.production.ProductionOutput;
import com.example.serviceproduction.domain.production.QualityCheck;
import java.time.LocalDateTime;
import java.util.List;

public interface ProductionService {

    ProductionOrder createOrder(ProductionOrder order);

    ProductionOrder updateOrder(Long id, ProductionOrder order);

    ProductionOrder getOrder(Long id);

    List<ProductionOrder> getAllOrders();

    ProductionBatch createBatch(Long orderId, ProductionBatch batch);

    List<ProductionBatch> getBatches(Long orderId);

    ProductionOutput registerOutput(Long batchId, ProductionOutput output);

    List<ProductionOutput> findOutputsBetween(LocalDateTime start, LocalDateTime end);

    QualityCheck recordQualityCheck(Long batchId, QualityCheck check);

    List<QualityCheck> getQualityChecks(Long batchId);
}

