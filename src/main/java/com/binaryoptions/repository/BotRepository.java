package com.binaryoptions.repository;

import com.binaryoptions.model.Bot;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BotRepository extends MongoRepository<Bot, String> {

    List<Bot> findByUserId(String userId);

    List<Bot> findByActiveTrue();

    List<Bot> findByActiveFalse();

    List<Bot> findByUserIdAndActive(String userId, boolean active);

    List<Bot> findByStrategyId(String strategyId);

    List<Bot> findByAssetPair(String assetPair);

    List<Bot> findByTradeType(String tradeType);

    long countByUserId(String userId);

    long countByActive(boolean active);

    @Query("{ 'userId': ?0, 'active': true }")
    List<Bot> findActiveByUserId(String userId);

    @Query("{ 'totalProfit': { $gt: 0 } }")
    List<Bot> findProfitableBots();

    @Query("{ 'userId': ?0, 'strategyId': ?1 }")
    List<Bot> findByUserIdAndStrategyId(String userId, String strategyId);

    @Query("{ 'winTrades': { $gt: ?0 } }")
    List<Bot> findByWinTradesGreaterThan(int winTrades);
}