package com.binaryoptions.service;

import com.binaryoptions.model.Trade;
import com.binaryoptions.repository.TradeRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TradeService {

    private final TradeRepository tradeRepository;

    public TradeService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    public Trade create(Trade trade) {
        trade.setCreatedAt(LocalDateTime.now());
        trade.setStatus("OPEN");
        return tradeRepository.save(trade);
    }

    public Optional<Trade> findById(String id) {
        return tradeRepository.findById(id);
    }

    public List<Trade> findAll() {
        return tradeRepository.findAll();
    }

    public List<Trade> findByUserId(String userId) {
        return tradeRepository.findByUserId(userId);
    }

    public List<Trade> findByStatus(String status) {
        return tradeRepository.findByStatus(status);
    }

    public List<Trade> findByUserIdAndStatus(String userId, String status) {
        return tradeRepository.findByUserIdAndStatus(userId, status);
    }

    public List<Trade> findByBotId(String botId) {
        return tradeRepository.findByBotId(botId);
    }

    public List<Trade> findByStrategyId(String strategyId) {
        return tradeRepository.findByStrategyId(strategyId);
    }

    public List<Trade> findByDateRange(LocalDateTime from, LocalDateTime to) {
        return tradeRepository.findByCreatedAtBetween(from, to);
    }

    public List<Trade> findWinningTrades(String userId) {
        return tradeRepository.findWinningTradesByUserId(userId);
    }

    public List<Trade> findLosingTrades(String userId) {
        return tradeRepository.findLosingTradesByUserId(userId);
    }

    // ✅ Fixed: convert Double from repository to BigDecimal
    public BigDecimal getTotalProfitByUserId(String userId) {
        Double result = tradeRepository.sumProfitByUserId(userId);
        if (result == null) return BigDecimal.ZERO;
        return BigDecimal.valueOf(result);
    }

    public long countByUserId(String userId) {
        return tradeRepository.countByUserId(userId);
    }

    public Trade update(Trade trade) {
        trade.setUpdatedAt(LocalDateTime.now());
        return tradeRepository.save(trade);
    }

    public Trade closeTrade(String id, String result, BigDecimal profit) {
        Trade trade = tradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trade not found"));
        trade.setStatus(result);
        trade.setProfit(profit);
        trade.setClosedAt(LocalDateTime.now());
        return tradeRepository.save(trade);
    }

    public void delete(String id) {
        tradeRepository.deleteById(id);
    }
}