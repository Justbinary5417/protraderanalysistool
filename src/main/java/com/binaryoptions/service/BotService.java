package com.binaryoptions.service;

import com.binaryoptions.model.Bot;
import com.binaryoptions.repository.BotRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BotService {

    private final BotRepository botRepository;

    public BotService(BotRepository botRepository) {
        this.botRepository = botRepository;
    }

    public Bot create(Bot bot) {
        bot.setActive(false);
        bot.setTotalTrades(0);
        bot.setWinTrades(0);
        bot.setLoseTrades(0);
        bot.setTotalProfit(BigDecimal.ZERO);
        bot.setCreatedAt(LocalDateTime.now());
        return botRepository.save(bot);
    }

    public Optional<Bot> findById(String id) {
        return botRepository.findById(id);
    }

    public List<Bot> findAll() {
        return botRepository.findAll();
    }

    public List<Bot> findByUserId(String userId) {
        return botRepository.findByUserId(userId);
    }

    public List<Bot> findAllActive() {
        return botRepository.findByActiveTrue();
    }

    public List<Bot> findActiveByUserId(String userId) {
        return botRepository.findActiveByUserId(userId);
    }

    public List<Bot> findByStrategyId(String strategyId) {
        return botRepository.findByStrategyId(strategyId);
    }

    public List<Bot> findByAssetPair(String assetPair) {
        return botRepository.findByAssetPair(assetPair);
    }

    public List<Bot> findProfitableBots() {
        return botRepository.findProfitableBots();
    }

    public Bot activate(String id) {
        Bot bot = botRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bot not found"));
        bot.setActive(true);
        bot.setUpdatedAt(LocalDateTime.now());
        return botRepository.save(bot);
    }

    public Bot deactivate(String id) {
        Bot bot = botRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bot not found"));
        bot.setActive(false);
        bot.setUpdatedAt(LocalDateTime.now());
        return botRepository.save(bot);
    }

    public Bot recordWin(String id, BigDecimal profit) {
        Bot bot = botRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bot not found"));
        bot.setTotalTrades(bot.getTotalTrades() + 1);
        bot.setWinTrades(bot.getWinTrades() + 1);
        bot.setTotalProfit(bot.getTotalProfit().add(profit));
        bot.setUpdatedAt(LocalDateTime.now());
        return botRepository.save(bot);
    }

    public Bot recordLoss(String id, BigDecimal loss) {
        Bot bot = botRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bot not found"));
        bot.setTotalTrades(bot.getTotalTrades() + 1);
        bot.setLoseTrades(bot.getLoseTrades() + 1);
        bot.setTotalProfit(bot.getTotalProfit().subtract(loss));
        bot.setUpdatedAt(LocalDateTime.now());
        return botRepository.save(bot);
    }

    public Bot update(Bot bot) {
        bot.setUpdatedAt(LocalDateTime.now());
        return botRepository.save(bot);
    }

    public void delete(String id) {
        botRepository.deleteById(id);
    }

    public long countByUserId(String userId) {
        return botRepository.countByUserId(userId);
    }
}