package com.binaryoptions.service;

import com.binaryoptions.model.Click;
import com.binaryoptions.repository.ClickRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ClickTrackingService {

    private final ClickRepository clickRepository;
    private final AffiliateLinkService affiliateLinkService;

    public ClickTrackingService(ClickRepository clickRepository,
                                 AffiliateLinkService affiliateLinkService) {
        this.clickRepository = clickRepository;
        this.affiliateLinkService = affiliateLinkService;
    }

    public Click trackClick(Click click) {
        click.setClickedAt(LocalDateTime.now());
        click.setConverted(false);
        affiliateLinkService.incrementClickCount(click.getAffiliateLinkId());
        return clickRepository.save(click);
    }

    public Optional<Click> findById(String id) {
        return clickRepository.findById(id);
    }

    public List<Click> findByAffiliateLinkId(String affiliateLinkId) {
        return clickRepository.findByAffiliateLinkId(affiliateLinkId);
    }

    public List<Click> findByUserId(String userId) {
        return clickRepository.findByUserId(userId);
    }

    public List<Click> findByIpAddress(String ipAddress) {
        return clickRepository.findByIpAddress(ipAddress);
    }

    public List<Click> findByCountry(String country) {
        return clickRepository.findByCountry(country);
    }

    public List<Click> findConverted() {
        return clickRepository.findByConverted(true);
    }

    public List<Click> findByDateRange(LocalDateTime from, LocalDateTime to) {
        return clickRepository.findByClickedAtBetween(from, to);
    }

    public List<Click> findByAffiliateLinkIdAndDateRange(String affiliateLinkId,
                                                          LocalDateTime from,
                                                          LocalDateTime to) {
        return clickRepository.findByAffiliateLinkIdAndDateRange(
                affiliateLinkId, from, to);
    }

    public Click markAsConverted(String id) {
        Click click = clickRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Click not found"));
        click.setConverted(true);
        return clickRepository.save(click);
    }

    public long countByAffiliateLinkId(String affiliateLinkId) {
        return clickRepository.countByAffiliateLinkId(affiliateLinkId);
    }

    public long countByUserId(String userId) {
        return clickRepository.countByUserId(userId);
    }

    public long countConverted() {
        return clickRepository.countByConverted(true);
    }

    public void delete(String id) {
        clickRepository.deleteById(id);
    }
}