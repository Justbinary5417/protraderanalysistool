package com.binaryoptions.service;

import com.binaryoptions.model.Commission;
import com.binaryoptions.repository.CommissionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommissionService {

    private final CommissionRepository commissionRepository;

    public CommissionService(CommissionRepository commissionRepository) {
        this.commissionRepository = commissionRepository;
    }

    public Commission create(Commission commission) {
        commission.setStatus("PENDING");
        commission.setCreatedAt(LocalDateTime.now());
        return commissionRepository.save(commission);
    }

    public Optional<Commission> findById(String id) {
        return commissionRepository.findById(id);
    }

    public List<Commission> findByUserId(String userId) {
        return commissionRepository.findByUserId(userId);
    }

    public List<Commission> findByAffiliateLinkId(String affiliateLinkId) {
        return commissionRepository.findByAffiliateLinkId(affiliateLinkId);
    }

    public List<Commission> findByStatus(String status) {
        return commissionRepository.findByStatus(status);
    }

    public List<Commission> findByUserIdAndStatus(String userId, String status) {
        return commissionRepository.findByUserIdAndStatus(userId, status);
    }

    public List<Commission> findPaidByUserId(String userId) {
        return commissionRepository.findPaidCommissionsByUserId(userId);
    }

    public List<Commission> findPendingByUserId(String userId) {
        return commissionRepository.findPendingCommissionsByUserId(userId);
    }

    public List<Commission> findByDateRange(LocalDateTime from, LocalDateTime to) {
        return commissionRepository.findByCreatedAtBetween(from, to);
    }

    // ✅ Fixed - convert Double from repository to BigDecimal
    public BigDecimal getTotalByUserId(String userId) {
        Double result = commissionRepository.sumByUserId(userId);
        if (result == null) return BigDecimal.ZERO;
        return BigDecimal.valueOf(result);
    }

    public Commission markAsPaid(String id) {
        Commission commission = commissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commission not found"));
        commission.setStatus("PAID");
        commission.setUpdatedAt(LocalDateTime.now());
        return commissionRepository.save(commission);
    }

    public Commission update(Commission commission) {
        commission.setUpdatedAt(LocalDateTime.now());
        return commissionRepository.save(commission);
    }

    public void delete(String id) {
        commissionRepository.deleteById(id);
    }

    public long countByUserId(String userId) {
        return commissionRepository.countByUserId(userId);
    }
}