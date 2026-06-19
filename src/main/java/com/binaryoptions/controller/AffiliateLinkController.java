package com.binaryoptions.controller;

import com.binaryoptions.model.AffiliateLink;
import com.binaryoptions.service.AffiliateLinkService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/affiliate-links")
public class AffiliateLinkController {

    private final AffiliateLinkService affiliateLinkService;

    public AffiliateLinkController(AffiliateLinkService affiliateLinkService) {
        this.affiliateLinkService = affiliateLinkService;
    }

    @PostMapping
    public ResponseEntity<AffiliateLink> create(@RequestBody AffiliateLink link) {
        if (affiliateLinkService.existsByCode(link.getCode())) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(affiliateLinkService.create(link));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AffiliateLink> findById(@PathVariable String id) {
        return affiliateLinkService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<AffiliateLink> findByCode(@PathVariable String code) {
        return affiliateLinkService.findByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AffiliateLink>> findByUserId(
            @PathVariable String userId) {
        return ResponseEntity.ok(affiliateLinkService.findByUserId(userId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<AffiliateLink>> findAllActive() {
        return ResponseEntity.ok(affiliateLinkService.findAllActive());
    }

    @GetMapping("/platform/{platform}")
    public ResponseEntity<List<AffiliateLink>> findByPlatform(
            @PathVariable String platform) {
        return ResponseEntity.ok(affiliateLinkService.findByPlatform(platform));
    }

    @GetMapping("/user/{userId}/platform/{platform}")
    public ResponseEntity<List<AffiliateLink>> findByUserIdAndPlatform(
            @PathVariable String userId,
            @PathVariable String platform) {
        return ResponseEntity.ok(
                affiliateLinkService.findByUserIdAndPlatform(userId, platform));
    }

    @GetMapping
    public ResponseEntity<List<AffiliateLink>> findAll() {
        return ResponseEntity.ok(affiliateLinkService.findAll());
    }

    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> countByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(affiliateLinkService.countByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AffiliateLink> update(@PathVariable String id,
                                                 @RequestBody AffiliateLink link) {
        if (!affiliateLinkService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        link.setId(id);
        return ResponseEntity.ok(affiliateLinkService.update(link));
    }

    @PutMapping("/{id}/click")
    public ResponseEntity<AffiliateLink> incrementClick(@PathVariable String id) {
        if (!affiliateLinkService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(affiliateLinkService.incrementClickCount(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!affiliateLinkService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        affiliateLinkService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }
}