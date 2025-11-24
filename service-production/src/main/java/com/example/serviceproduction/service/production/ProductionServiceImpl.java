package com.example.serviceproduction.service.production;

import com.example.serviceproduction.domain.production.ProductionBatch;
import com.example.serviceproduction.domain.production.ProductionBatchRepository;
import com.example.serviceproduction.domain.production.ProductionOrder;
import com.example.serviceproduction.domain.production.ProductionOrderRepository;
import com.example.serviceproduction.domain.production.ProductionOutput;
import com.example.serviceproduction.domain.production.ProductionOutputRepository;
import com.example.serviceproduction.domain.production.QualityCheck;
import com.example.serviceproduction.domain.production.QualityCheckRepository;
import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductionServiceImpl implements ProductionService {

    private final ProductionOrderRepository orderRepository;
    private final ProductionBatchRepository batchRepository;
    private final ProductionOutputRepository outputRepository;
    private final QualityCheckRepository qualityCheckRepository;

    @Override
    public ProductionOrder createOrder(ProductionOrder order) {
        return orderRepository.save(order);
    }

    @Override
    public ProductionOrder updateOrder(Long id, ProductionOrder order) {
        ProductionOrder existing = getOrder(id);
        existing.setProductCode(order.getProductCode());
        existing.setQuantity(order.getQuantity());
        existing.setStatus(order.getStatus());
        existing.setScheduledDate(order.getScheduledDate());
        return orderRepository.save(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductionOrder getOrder(Long id) {
        return orderRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Production order not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductionOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public ProductionBatch createBatch(Long orderId, ProductionBatch batch) {
        ProductionOrder order = getOrder(orderId);
        batch.setOrder(order);
        return batchRepository.save(batch);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductionBatch> getBatches(Long orderId) {
        if (!orderRepository.existsById(orderId)) {
            throw new EntityNotFoundException("Production order not found: " + orderId);
        }
        return batchRepository.findByOrderId(orderId);
    }

    @Override
    public ProductionOutput registerOutput(Long batchId, ProductionOutput output) {
        ProductionBatch batch =
                batchRepository
                        .findById(batchId)
                        .orElseThrow(() -> new EntityNotFoundException("Batch not found: " + batchId));
        output.setBatch(batch);
        return outputRepository.save(output);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductionOutput> findOutputsBetween(LocalDateTime start, LocalDateTime end) {
        return outputRepository.findByRecordedAtBetween(start, end);
    }

    @Override
    public QualityCheck recordQualityCheck(Long batchId, QualityCheck check) {
        ProductionBatch batch =
                batchRepository
                        .findById(batchId)
                        .orElseThrow(() -> new EntityNotFoundException("Batch not found: " + batchId));
        check.setBatch(batch);
        return qualityCheckRepository.save(check);
    }

    @Override
    @Transactional(readOnly = true)
    public List<QualityCheck> getQualityChecks(Long batchId) {
        if (!batchRepository.existsById(batchId)) {
            throw new EntityNotFoundException("Batch not found: " + batchId);
        }
        return qualityCheckRepository.findByBatchId(batchId);
    }
}

