package com.binaryoptions.controller;

import com.binaryoptions.model.Trade;
import com.binaryoptions.service.TradeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeService tradeService;

    public TradeController(TradeService tradeService) {
        this.tradeService = tradeService;
    }

    @PostMapping
    public ResponseEntity<Trade> create(@RequestBody Trade trade) {
        return ResponseEntity.ok(tradeService.create(trade));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trade> findById(@PathVariable String id) {
        return tradeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Trade>> findAll() {
        return ResponseEntity.ok(tradeService.findAll());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Trade>> findByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(tradeService.findByUserId(userId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Trade>> findByStatus(@PathVariable String status) {
        return ResponseEntity.ok(tradeService.findByStatus(status));
    }

    @GetMapping("/user/{userId}/status/{status}")
    public ResponseEntity<List<Trade>> findByUserIdAndStatus(
            @PathVariable String userId,
            @PathVariable String status) {
        return ResponseEntity.ok(
                tradeService.findByUserIdAndStatus(userId, status));
    }

    @GetMapping("/bot/{botId}")
    public ResponseEntity<List<Trade>> findByBotId(@PathVariable String botId) {
        return ResponseEntity.ok(tradeService.findByBotId(botId));
    }

    @GetMapping("/strategy/{strategyId}")
    public ResponseEntity<List<Trade>> findByStrategyId(
            @PathVariable String strategyId) {
        return ResponseEntity.ok(tradeService.findByStrategyId(strategyId));
    }

    @GetMapping("/user/{userId}/wins")
    public ResponseEntity<List<Trade>> findWinningTrades(
            @PathVariable String userId) {
        return ResponseEntity.ok(tradeService.findWinningTrades(userId));
    }

    @GetMapping("/user/{userId}/losses")
    public ResponseEntity<List<Trade>> findLosingTrades(
            @PathVariable String userId) {
        return ResponseEntity.ok(tradeService.findLosingTrades(userId));
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<Trade>> findByDateRange(
            @RequestParam LocalDateTime from,
            @RequestParam LocalDateTime to) {
        return ResponseEntity.ok(tradeService.findByDateRange(from, to));
    }

    @GetMapping("/user/{userId}/profit")
    public ResponseEntity<BigDecimal> getTotalProfit(
            @PathVariable String userId) {
        return ResponseEntity.ok(tradeService.getTotalProfitByUserId(userId));
    }

    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> countByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(tradeService.countByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trade> update(@PathVariable String id,
                                        @RequestBody Trade trade) {
        if (!tradeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        trade.setId(id);
        return ResponseEntity.ok(tradeService.update(trade));
    }

    @PutMapping("/{id}/close")
    public ResponseEntity<Trade> closeTrade(
            @PathVariable String id,
            @RequestParam String result,
            @RequestParam BigDecimal profit) {
        return ResponseEntity.ok(tradeService.closeTrade(id, result, profit));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!tradeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        tradeService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }
}