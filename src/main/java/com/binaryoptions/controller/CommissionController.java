package com.binaryoptions.controller;

import com.binaryoptions.model.Commission;
import com.binaryoptions.service.CommissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/commissions")
public class CommissionController {

    private final CommissionService commissionService;

    public CommissionController(CommissionService commissionService) {
        this.commissionService = commissionService;
    }

    @PostMapping
    public ResponseEntity<Commission> create(@RequestBody Commission commission) {
        return ResponseEntity.ok(commissionService.create(commission));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Commission> findById(@PathVariable String id) {
        return commissionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Commission>> findByUserId(
            @PathVariable String userId) {
        return ResponseEntity.ok(commissionService.findByUserId(userId));
    }

    @GetMapping("/affiliate-link/{affiliateLinkId}")
    public ResponseEntity<List<Commission>> findByAffiliateLinkId(
            @PathVariable String affiliateLinkId) {
        return ResponseEntity.ok(
                commissionService.findByAffiliateLinkId(affiliateLinkId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Commission>> findByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(commissionService.findByStatus(status));
    }

    @GetMapping("/user/{userId}/status/{status}")
    public ResponseEntity<List<Commission>> findByUserIdAndStatus(
            @PathVariable String userId,
            @PathVariable String status) {
        return ResponseEntity.ok(
                commissionService.findByUserIdAndStatus(userId, status));
    }

    @GetMapping("/user/{userId}/paid")
    public ResponseEntity<List<Commission>> findPaidByUserId(
            @PathVariable String userId) {
        return ResponseEntity.ok(commissionService.findPaidByUserId(userId));
    }

    @GetMapping("/user/{userId}/pending")
    public ResponseEntity<List<Commission>> findPendingByUserId(
            @PathVariable String userId) {
        return ResponseEntity.ok(commissionService.findPendingByUserId(userId));
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<Commission>> findByDateRange(
            @RequestParam LocalDateTime from,
            @RequestParam LocalDateTime to) {
        return ResponseEntity.ok(commissionService.findByDateRange(from, to));
    }

    @GetMapping("/user/{userId}/total")
    public ResponseEntity<BigDecimal> getTotalByUserId(
            @PathVariable String userId) {
        return ResponseEntity.ok(commissionService.getTotalByUserId(userId));
    }

    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> countByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(commissionService.countByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Commission> update(@PathVariable String id,
                                              @RequestBody Commission commission) {
        if (!commissionService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        commission.setId(id);
        return ResponseEntity.ok(commissionService.update(commission));
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<Commission> markAsPaid(@PathVariable String id) {
        if (!commissionService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(commissionService.markAsPaid(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!commissionService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        commissionService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }
}