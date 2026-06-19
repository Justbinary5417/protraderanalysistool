package com.binaryoptions.controller;

import com.binaryoptions.model.Bot;
import com.binaryoptions.model.Commission;
import com.binaryoptions.model.Strategy;
import com.binaryoptions.model.Trade;
import com.binaryoptions.model.User;
import com.binaryoptions.service.BotService;
import com.binaryoptions.service.CommissionService;
import com.binaryoptions.service.StrategyService;
import com.binaryoptions.service.TradeService;
import com.binaryoptions.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;
    private final TradeService tradeService;
    private final CommissionService commissionService;
    private final StrategyService strategyService;
    private final BotService botService;

    public AdminController(UserService userService,
                           TradeService tradeService,
                           CommissionService commissionService,
                           StrategyService strategyService,
                           BotService botService) {
        this.userService = userService;
        this.tradeService = tradeService;
        this.commissionService = commissionService;
        this.strategyService = strategyService;
        this.botService = botService;
    }

    // ── User Management ──────────────────────────────

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/users/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(
            @PathVariable String role) {
        return ResponseEntity.ok(userService.findByRole(role));
    }

    @GetMapping("/users/active")
    public ResponseEntity<List<User>> getActiveUsers() {
        return ResponseEntity.ok(userService.findAllActive());
    }

    @GetMapping("/users/role/{role}/count")
    public ResponseEntity<Long> countUsersByRole(@PathVariable String role) {
        return ResponseEntity.ok(userService.countByRole(role));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        if (!userService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        userService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }

    // ── Trade Management ─────────────────────────────

    @GetMapping("/trades")
    public ResponseEntity<List<Trade>> getAllTrades() {
        return ResponseEntity.ok(tradeService.findAll());
    }

    @GetMapping("/trades/user/{userId}")
    public ResponseEntity<List<Trade>> getTradesByUser(
            @PathVariable String userId) {
        return ResponseEntity.ok(tradeService.findByUserId(userId));
    }

    @GetMapping("/trades/status/{status}")
    public ResponseEntity<List<Trade>> getTradesByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(tradeService.findByStatus(status));
    }

    @GetMapping("/trades/user/{userId}/profit")
    public ResponseEntity<BigDecimal> getTotalProfit(
            @PathVariable String userId) {
        return ResponseEntity.ok(tradeService.getTotalProfitByUserId(userId));
    }

    @GetMapping("/trades/user/{userId}/count")
    public ResponseEntity<Long> countTradesByUser(
            @PathVariable String userId) {
        return ResponseEntity.ok(tradeService.countByUserId(userId));
    }

    @DeleteMapping("/trades/{id}")
    public ResponseEntity<Void> deleteTrade(@PathVariable String id) {
        if (!tradeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        tradeService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }

    // ── Commission Management ─────────────────────────

    @GetMapping("/commissions/user/{userId}")
    public ResponseEntity<List<Commission>> getCommissionsByUser(
            @PathVariable String userId) {
        return ResponseEntity.ok(commissionService.findByUserId(userId));
    }

    @GetMapping("/commissions/user/{userId}/total")
    public ResponseEntity<BigDecimal> getTotalCommission(
            @PathVariable String userId) {
        return ResponseEntity.ok(commissionService.getTotalByUserId(userId));
    }

    @GetMapping("/commissions/user/{userId}/pending")
    public ResponseEntity<List<Commission>> getPendingCommissions(
            @PathVariable String userId) {
        return ResponseEntity.ok(commissionService.findPendingByUserId(userId));
    }

    @PutMapping("/commissions/{id}/pay")
    public ResponseEntity<Commission> payCommission(@PathVariable String id) {
        if (!commissionService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(commissionService.markAsPaid(id));
    }

    @DeleteMapping("/commissions/{id}")
    public ResponseEntity<Void> deleteCommission(@PathVariable String id) {
        if (!commissionService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        commissionService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }

    // ── Strategy Management ───────────────────────────

    @GetMapping("/strategies")
    public ResponseEntity<List<Strategy>> getAllStrategies() {
        return ResponseEntity.ok(strategyService.findAll());
    }

    @GetMapping("/strategies/active")
    public ResponseEntity<List<Strategy>> getActiveStrategies() {
        return ResponseEntity.ok(strategyService.findActive());
    }

    @DeleteMapping("/strategies/{id}")
    public ResponseEntity<Void> deleteStrategy(@PathVariable String id) {
        if (!strategyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        strategyService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }

    // ── Bot Management ────────────────────────────────

    @GetMapping("/bots")
    public ResponseEntity<List<Bot>> getAllBots() {
        return ResponseEntity.ok(botService.findAll());
    }

    @GetMapping("/bots/active")
    public ResponseEntity<List<Bot>> getAllActiveBots() {
        return ResponseEntity.ok(botService.findAllActive());
    }

    @GetMapping("/bots/profitable")
    public ResponseEntity<List<Bot>> getProfitableBots() {
        return ResponseEntity.ok(botService.findProfitableBots());
    }

    @PutMapping("/bots/{id}/activate")
    public ResponseEntity<Bot> activateBot(@PathVariable String id) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(botService.activate(id));
    }

    @PutMapping("/bots/{id}/deactivate")
    public ResponseEntity<Bot> deactivateBot(@PathVariable String id) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(botService.deactivate(id));
    }

    @DeleteMapping("/bots/{id}")
    public ResponseEntity<Void> deleteBot(@PathVariable String id) {
        if (!botService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        botService.delete(id);
        return ResponseEntity.ok().<Void>build();
    }
}