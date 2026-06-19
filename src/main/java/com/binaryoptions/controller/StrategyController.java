package com.binaryoptions.controller;

import com.binaryoptions.model.Strategy;
import com.binaryoptions.service.StrategyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/strategies")
public class StrategyController {

    private final StrategyService strategyService;

    public StrategyController(StrategyService strategyService) {
        this.strategyService = strategyService;
    }

    @PostMapping
    public ResponseEntity<Strategy> create(@RequestBody Strategy strategy) {
        return ResponseEntity.ok(strategyService.create(strategy));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Strategy> findById(@PathVariable String id) {
        return strategyService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Strategy>> findAll() {
        return ResponseEntity.ok(strategyService.findAll());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Strategy>> findByUserId(
            @PathVariable String userId) {
        return ResponseEntity.ok(strategyService.findByUserId(userId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<Strategy>> findActive() {
        return ResponseEntity.ok(strategyService.findActive());
    }

    @GetMapping("/difficulty/{level}")
    public ResponseEntity<List<Strategy>> findByDifficultyLevel(
            @PathVariable String level) {
        return ResponseEntity.ok(strategyService.findByDifficultyLevel(level));
    }

    @GetMapping("/market/{marketType}")
    public ResponseEntity<List<Strategy>> findByMarketType(
            @PathVariable String marketType) {
        return ResponseEntity.ok(strategyService.findByMarketType(marketType));
    }

    @GetMapping("/trade-type/{tradeType}")
    public ResponseEntity<List<Strategy>> findByTradeType(
            @PathVariable String tradeType) {
        return ResponseEntity.ok(strategyService.findByTradeType(tradeType));
    }

    @GetMapping("/timeframe/{timeframe}")
    public ResponseEntity<List<Strategy>> findByTimeframe(
            @PathVariable String timeframe) {
        return ResponseEntity.ok(strategyService.findByTimeframe(timeframe));
    }

    @GetMapping("/active/difficulty/{level}")
    public ResponseEntity<List<Strategy>> findActiveByDifficultyLevel(
            @PathVariable String level) {
        return ResponseEntity.ok(
                strategyService.findActiveByDifficultyLevel(level));
    }

    @GetMapping("/win-rate/{minWinRate}")
    public ResponseEntity<List<Strategy>> findByMinWinRate(
            @PathVariable BigDecimal minWinRate) {
        return ResponseEntity.ok(strategyService.findByMinWinRate(minWinRate));
    }

    @GetMapping("/success-rate/{successRate}")
    public ResponseEntity<List<Strategy>> findBySuccessRate(
            @PathVariable BigDecimal successRate) {
        return ResponseEntity.ok(strategyService.findBySuccessRate(successRate));
    }

    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> countByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(strategyService.countByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Strategy> update(@PathVariable String id,
                                           @RequestBody Strategy strategy) {
        if (!strategyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        strategy.setId(id);
        return ResponseEntity.ok(strategyService.update(strategy));
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<Strategy> activate(@PathVariable String id) {
        if (!strategyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(strategyService.activate(id));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Strategy> deactivate(@PathVariable String id) {
        if (!strategyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(strategyService.deactivate(id));
    }

    @PutMapping("/{id}/win")
    public ResponseEntity<Strategy> recordWin(@PathVariable String id) {
        if (!strategyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(strategyService.recordWin(id));
    }

    @PutMapping("/{id}/loss")
    public ResponseEntity<Strategy> recordLoss(@PathVariable String id) {
        if (!strategyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(strategyService.recordLoss(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!strategyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        strategyService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }
}