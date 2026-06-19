package com.binaryoptions.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "strategies")
public class Strategy {

    @Id
    private String id;

    private String userId;
    private String name;
    private String description;
    private String difficultyLevel;
    private String marketType;
    private String tradeType;
    private String timeframe;
    private BigDecimal minWinRate;
    private BigDecimal successRate;
    private boolean active;
    private int totalTrades;
    private int winTrades;
    private int loseTrades;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Strategy() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public String getMarketType() { return marketType; }
    public void setMarketType(String marketType) { this.marketType = marketType; }

    public String getTradeType() { return tradeType; }
    public void setTradeType(String tradeType) { this.tradeType = tradeType; }

    public String getTimeframe() { return timeframe; }
    public void setTimeframe(String timeframe) { this.timeframe = timeframe; }

    public BigDecimal getMinWinRate() { return minWinRate; }
    public void setMinWinRate(BigDecimal minWinRate) { this.minWinRate = minWinRate; }

    public BigDecimal getSuccessRate() { return successRate; }
    public void setSuccessRate(BigDecimal successRate) { this.successRate = successRate; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public int getTotalTrades() { return totalTrades; }
    public void setTotalTrades(int totalTrades) { this.totalTrades = totalTrades; }

    public int getWinTrades() { return winTrades; }
    public void setWinTrades(int winTrades) { this.winTrades = winTrades; }

    public int getLoseTrades() { return loseTrades; }
    public void setLoseTrades(int loseTrades) { this.loseTrades = loseTrades; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}