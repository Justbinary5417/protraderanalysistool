package com.binaryoptions.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "bots")
public class Bot {

    @Id
    private String id;

    private String userId;
    private String name;
    private String description;
    private String strategyId;
    private String assetPair;
    private String tradeType;
    private BigDecimal tradeAmount;
    private boolean active;
    private int totalTrades;
    private int winTrades;
    private int loseTrades;
    private BigDecimal totalProfit;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Bot() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStrategyId() { return strategyId; }
    public void setStrategyId(String strategyId) { this.strategyId = strategyId; }

    public String getAssetPair() { return assetPair; }
    public void setAssetPair(String assetPair) { this.assetPair = assetPair; }

    public String getTradeType() { return tradeType; }
    public void setTradeType(String tradeType) { this.tradeType = tradeType; }

    public BigDecimal getTradeAmount() { return tradeAmount; }
    public void setTradeAmount(BigDecimal tradeAmount) { this.tradeAmount = tradeAmount; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public int getTotalTrades() { return totalTrades; }
    public void setTotalTrades(int totalTrades) { this.totalTrades = totalTrades; }

    public int getWinTrades() { return winTrades; }
    public void setWinTrades(int winTrades) { this.winTrades = winTrades; }

    public int getLoseTrades() { return loseTrades; }
    public void setLoseTrades(int loseTrades) { this.loseTrades = loseTrades; }

    public BigDecimal getTotalProfit() { return totalProfit; }
    public void setTotalProfit(BigDecimal totalProfit) { this.totalProfit = totalProfit; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}