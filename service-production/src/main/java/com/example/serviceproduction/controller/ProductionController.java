package com.example.serviceproduction.controller;

import com.example.serviceproduction.domain.production.ProductionBatch;
import com.example.serviceproduction.domain.production.ProductionOrder;
import com.example.serviceproduction.domain.production.ProductionOutput;
import com.example.serviceproduction.domain.production.QualityCheck;
import com.example.serviceproduction.service.production.ProductionService;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/production")
@RequiredArgsConstructor
public class ProductionController {

    private final ProductionService productionService;

    @PostMapping("/orders")
    public ProductionOrder createOrder(@RequestBody ProductionOrder order) {
        return productionService.createOrder(order);
    }

    @GetMapping("/orders")
    public List<ProductionOrder> listOrders() {
        return productionService.getAllOrders();
    }

    @GetMapping("/orders/{orderId}/batches")
    public List<ProductionBatch> listBatches(@PathVariable Long orderId) {
        return productionService.getBatches(orderId);
    }

    @PostMapping("/orders/{orderId}/batches")
    public ProductionBatch createBatch(@PathVariable Long orderId, @RequestBody ProductionBatch batch) {
        return productionService.createBatch(orderId, batch);
    }

    @PostMapping("/batches/{batchId}/outputs")
    public ProductionOutput registerOutput(
            @PathVariable Long batchId, @RequestBody ProductionOutput output) {
        return productionService.registerOutput(batchId, output);
    }

    @GetMapping("/outputs")
    public List<ProductionOutput> listOutputsBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return productionService.findOutputsBetween(start, end);
    }

    @PostMapping("/batches/{batchId}/quality")
    public QualityCheck recordQuality(@PathVariable Long batchId, @RequestBody QualityCheck check) {
        return productionService.recordQualityCheck(batchId, check);
    }

    @GetMapping("/batches/{batchId}/quality")
    public List<QualityCheck> listQuality(@PathVariable Long batchId) {
        return productionService.getQualityChecks(batchId);
    }
}

