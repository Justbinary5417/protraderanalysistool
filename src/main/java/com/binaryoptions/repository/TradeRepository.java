package com.binaryoptions.repository;

import com.binaryoptions.model.Trade;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TradeRepository extends MongoRepository<Trade, String> {

    List<Trade> findByUserId(String userId);

    List<Trade> findByStatus(String status);

    List<Trade> findByUserIdAndStatus(String userId, String status);

    List<Trade> findByBotId(String botId);

    List<Trade> findByStrategyId(String strategyId);

    List<Trade> findByAssetPair(String assetPair);

    List<Trade> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);

    long countByUserId(String userId);

    long countByStatus(String status);

    @Query("{ 'userId': ?0, 'status': 'WIN' }")
    List<Trade> findWinningTradesByUserId(String userId);

    @Query("{ 'userId': ?0, 'status': 'LOSE' }")
    List<Trade> findLosingTradesByUserId(String userId);

    @Query("{ 'userId': ?0, 'profit': { $gt: 0 } }")
    List<Trade> findProfitableTradesByUserId(String userId);

    @Query(value = "{ 'userId': ?0 }", fields = "{ 'profit': 1 }")
    List<Trade> findProfitsByUserId(String userId);

    // ✅ Fixed - Double instead of BigDecimal for Java 21 compatibility
    @Aggregation(pipeline = {
        "{ '$match': { 'userId': ?0 } }",
        "{ '$group': { '_id': null, 'total': { '$sum': '$profit' } } }",
        "{ '$project': { '_id': 0, 'total': 1 } }"
    })
    Double sumProfitByUserId(String userId);
}