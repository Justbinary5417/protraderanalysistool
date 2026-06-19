package com.binaryoptions.service;

import com.binaryoptions.model.AffiliateLink;
import com.binaryoptions.repository.AffiliateLinkRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AffiliateLinkService {

    private final AffiliateLinkRepository affiliateLinkRepository;

    public AffiliateLinkService(AffiliateLinkRepository affiliateLinkRepository) {
        this.affiliateLinkRepository = affiliateLinkRepository;
    }

    public AffiliateLink create(AffiliateLink link) {
        link.setActive(true);
        link.setClickCount(0);
        link.setCreatedAt(LocalDateTime.now());
        return affiliateLinkRepository.save(link);
    }

    public Optional<AffiliateLink> findById(String id) {
        return affiliateLinkRepository.findById(id);
    }

    public Optional<AffiliateLink> findByCode(String code) {
        return affiliateLinkRepository.findByCode(code);
    }

    public List<AffiliateLink> findByUserId(String userId) {
        return affiliateLinkRepository.findByUserId(userId);
    }

    public List<AffiliateLink> findAllActive() {
        return affiliateLinkRepository.findByActive(true);
    }

    public List<AffiliateLink> findByPlatform(String platform) {
        return affiliateLinkRepository.findByPlatform(platform);
    }

    public List<AffiliateLink> findByUserIdAndPlatform(String userId,
                                                        String platform) {
        return affiliateLinkRepository.findByUserIdAndPlatform(userId, platform);
    }

    public List<AffiliateLink> findAll() {
        return affiliateLinkRepository.findAll();
    }

    public AffiliateLink update(AffiliateLink link) {
        link.setUpdatedAt(LocalDateTime.now());
        return affiliateLinkRepository.save(link);
    }

    public AffiliateLink incrementClickCount(String id) {
        AffiliateLink link = affiliateLinkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Affiliate link not found"));
        link.setClickCount(link.getClickCount() + 1);
        link.setUpdatedAt(LocalDateTime.now());
        return affiliateLinkRepository.save(link);
    }

    public void delete(String id) {
        affiliateLinkRepository.deleteById(id);
    }

    public boolean existsByCode(String code) {
        return affiliateLinkRepository.existsByCode(code);
    }

    public long countByUserId(String userId) {
        return affiliateLinkRepository.countByUserId(userId);
    }
}