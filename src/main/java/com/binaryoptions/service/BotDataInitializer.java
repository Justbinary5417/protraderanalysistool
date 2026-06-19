package com.binaryoptions.service;

import com.binaryoptions.model.Bot;
import com.binaryoptions.repository.BotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class BotDataInitializer implements CommandLineRunner {

    private final BotRepository botRepository;

    public BotDataInitializer(BotRepository botRepository) {
        this.botRepository = botRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // Only seed if no bots exist yet
        if (botRepository.count() > 0) {
            System.out.println("✅ Bots already seeded — skipping.");
            return;
        }

        List<Bot> bots = List.of(

            createBot(
                "P1Automated Robot",
                "Even/Odd digit strategy with martingale on loss. Trades Volatility 10 (1s) Index automatically.",
                "Volatility 10 (1s)",
                "EVEN/ODD",
                new BigDecimal("0.50"),
                "HIGH"
            ),

            createBot(
                "P2Automated Robot",
                "Even/Odd digit strategy with martingale recovery. Parallel bot running alongside P1.",
                "Volatility 10 (1s)",
                "EVEN/ODD",
                new BigDecimal("0.50"),
                "HIGH"
            ),

            createBot(
                "Falcon Robot",
                "Fast and aggressive short-term trader. Targets quick wins on EUR/USD with high frequency.",
                "EUR/USD",
                "CALL/PUT",
                new BigDecimal("1.00"),
                "HIGH"
            ),

            createBot(
                "Titan Robot",
                "Steady high-volume powerhouse. Consistent medium-risk trading on BTC/USD.",
                "BTC/USD",
                "CALL",
                new BigDecimal("5.00"),
                "MEDIUM"
            ),

            createBot(
                "Viper Robot",
                "Precision strike on volatile markets. Targets PUT opportunities on GBP/USD.",
                "GBP/USD",
                "PUT",
                new BigDecimal("2.00"),
                "HIGH"
            ),

            createBot(
                "Sentinel Robot",
                "Safe and consistent low-risk trader. Ideal for beginners on EUR/USD.",
                "EUR/USD",
                "CALL/PUT",
                new BigDecimal("1.00"),
                "LOW"
            ),

            createBot(
                "Nova Robot",
                "Crypto specialist bot. Advanced algorithm targeting ETH/USD opportunities.",
                "ETH/USD",
                "CALL/PUT",
                new BigDecimal("10.00"),
                "MEDIUM"
            )
        );

        botRepository.saveAll(bots);
        System.out.println("🤖 Successfully seeded " + bots.size() + " bots into MongoDB!");
    }

    private Bot createBot(String name, String description, String assetPair,
                          String tradeType, BigDecimal tradeAmount, String riskLevel) {
        Bot bot = new Bot();
        bot.setName(name);
        bot.setDescription(description);
        bot.setAssetPair(assetPair);
        bot.setTradeType(tradeType);
        bot.setTradeAmount(tradeAmount);
        bot.setActive(false);
        bot.setTotalTrades(0);
        bot.setWinTrades(0);
        bot.setLoseTrades(0);
        bot.setTotalProfit(BigDecimal.ZERO);
        bot.setCreatedAt(LocalDateTime.now());
        return bot;
    }
}