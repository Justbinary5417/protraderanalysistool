package com.binaryoptions.controller;

import com.binaryoptions.model.Bot;
import com.binaryoptions.service.BotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/bots")
public class BotController {

    private final BotService botService;

    public BotController(BotService botService) {
        this.botService = botService;
    }

    @PostMapping
    public ResponseEntity<Bot> create(@RequestBody Bot bot) {
        return ResponseEntity.ok(botService.create(bot));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bot> findById(@PathVariable String id) {
        return botService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Bot>> findAll() {
        return ResponseEntity.ok(botService.findAll());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Bot>> findByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(botService.findByUserId(userId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<Bot>> findAllActive() {
        return ResponseEntity.ok(botService.findAllActive());
    }

    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<Bot>> findActiveByUserId(
            @PathVariable String userId) {
        return ResponseEntity.ok(botService.findActiveByUserId(userId));
    }

    @GetMapping("/strategy/{strategyId}")
    public ResponseEntity<List<Bot>> findByStrategyId(
            @PathVariable String strategyId) {
        return ResponseEntity.ok(botService.findByStrategyId(strategyId));
    }

    @GetMapping("/asset/{assetPair}")
    public ResponseEntity<List<Bot>> findByAssetPair(
            @PathVariable String assetPair) {
        return ResponseEntity.ok(botService.findByAssetPair(assetPair));
    }

    @GetMapping("/profitable")
    public ResponseEntity<List<Bot>> findProfitableBots() {
        return ResponseEntity.ok(botService.findProfitableBots());
    }

    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> countByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(botService.countByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bot> update(@PathVariable String id,
                                      @RequestBody Bot bot) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        bot.setId(id);
        return ResponseEntity.ok(botService.update(bot));
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<Bot> activate(@PathVariable String id) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(botService.activate(id));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Bot> deactivate(@PathVariable String id) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(botService.deactivate(id));
    }

    @PutMapping("/{id}/win")
    public ResponseEntity<Bot> recordWin(@PathVariable String id,
                                          @RequestParam BigDecimal profit) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(botService.recordWin(id, profit));
    }

    @PutMapping("/{id}/loss")
    public ResponseEntity<Bot> recordLoss(@PathVariable String id,
                                           @RequestParam BigDecimal loss) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(botService.recordLoss(id, loss));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        botService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }
}