package com.binaryoptions.service;

import com.binaryoptions.model.Strategy;
import com.binaryoptions.repository.StrategyRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StrategyService {

    private final StrategyRepository strategyRepository;

    public StrategyService(StrategyRepository strategyRepository) {
        this.strategyRepository = strategyRepository;
    }

    public Strategy create(Strategy strategy) {
        strategy.setActive(true);
        strategy.setTotalTrades(0);
        strategy.setWinTrades(0);
        strategy.setLoseTrades(0);
        strategy.setSuccessRate(BigDecimal.ZERO);
        strategy.setCreatedAt(LocalDateTime.now());
        return strategyRepository.save(strategy);
    }

    public Optional<Strategy> findById(String id) {
        return strategyRepository.findById(id);
    }

    public List<Strategy> findAll() {
        return strategyRepository.findAll();
    }

    public List<Strategy> findByUserId(String userId) {
        return strategyRepository.findByUserId(userId);
    }

    public List<Strategy> findActive() {
        return strategyRepository.findByActiveTrue();
    }

    public List<Strategy> findByDifficultyLevel(String level) {
        return strategyRepository.findByDifficultyLevel(level);
    }

    public List<Strategy> findByMarketType(String marketType) {
        return strategyRepository.findByMarketType(marketType);
    }

    public List<Strategy> findByTradeType(String tradeType) {
        return strategyRepository.findByTradeType(tradeType);
    }

    public List<Strategy> findByTimeframe(String timeframe) {
        return strategyRepository.findByTimeframe(timeframe);
    }

    public List<Strategy> findActiveByDifficultyLevel(String level) {
        return strategyRepository.findActiveByDifficultyLevel(level);
    }

    public List<Strategy> findByMinWinRate(BigDecimal minWinRate) {
        return strategyRepository.findByMinWinRate(minWinRate);
    }

    public List<Strategy> findBySuccessRate(BigDecimal successRate) {
        return strategyRepository.findBySuccessRateGreaterThan(successRate);
    }

    public Strategy recordWin(String id) {
        Strategy strategy = strategyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Strategy not found"));
        strategy.setTotalTrades(strategy.getTotalTrades() + 1);
        strategy.setWinTrades(strategy.getWinTrades() + 1);
        updateSuccessRate(strategy);
        strategy.setUpdatedAt(LocalDateTime.now());
        return strategyRepository.save(strategy);
    }

    public Strategy recordLoss(String id) {
        Strategy strategy = strategyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Strategy not found"));
        strategy.setTotalTrades(strategy.getTotalTrades() + 1);
        strategy.setLoseTrades(strategy.getLoseTrades() + 1);
        updateSuccessRate(strategy);
        strategy.setUpdatedAt(LocalDateTime.now());
        return strategyRepository.save(strategy);
    }

    private void updateSuccessRate(Strategy strategy) {
        if (strategy.getTotalTrades() > 0) {
            BigDecimal winRate = BigDecimal.valueOf(strategy.getWinTrades())
                    .divide(BigDecimal.valueOf(strategy.getTotalTrades()),
                            2, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            strategy.setSuccessRate(winRate);
        }
    }

    public Strategy activate(String id) {
        Strategy strategy = strategyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Strategy not found"));
        strategy.setActive(true);
        strategy.setUpdatedAt(LocalDateTime.now());
        return strategyRepository.save(strategy);
    }

    public Strategy deactivate(String id) {
        Strategy strategy = strategyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Strategy not found"));
        strategy.setActive(false);
        strategy.setUpdatedAt(LocalDateTime.now());
        return strategyRepository.save(strategy);
    }

    public Strategy update(Strategy strategy) {
        strategy.setUpdatedAt(LocalDateTime.now());
        return strategyRepository.save(strategy);
    }

    public void delete(String id) {
        strategyRepository.deleteById(id);
    }

    public long countByUserId(String userId) {
        return strategyRepository.countByUserId(userId);
    }
}