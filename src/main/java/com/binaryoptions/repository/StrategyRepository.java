package com.binaryoptions.repository;

import com.binaryoptions.model.Strategy;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface StrategyRepository extends MongoRepository<Strategy, String> {

    List<Strategy> findByUserId(String userId);

    List<Strategy> findByActiveTrue();

    List<Strategy> findByActiveFalse();

    List<Strategy> findByDifficultyLevel(String difficultyLevel);

    List<Strategy> findByMarketType(String marketType);

    List<Strategy> findByTradeType(String tradeType);

    List<Strategy> findByTimeframe(String timeframe);

    List<Strategy> findByUserIdAndActive(String userId, boolean active);

    long countByUserId(String userId);

    long countByActive(boolean active);

    @Query("{ 'active': true, 'difficultyLevel': ?0 }")
    List<Strategy> findActiveByDifficultyLevel(String difficultyLevel);

    @Query("{ 'minWinRate': { $gte: ?0 } }")
    List<Strategy> findByMinWinRate(@org.springframework.data.repository.query.Param("minWinRate") BigDecimal minWinRate);

    @Query("{ 'userId': ?0, 'marketType': ?1 }")
    List<Strategy> findByUserIdAndMarketType(String userId, String marketType);

    @Query("{ 'successRate': { $gte: ?0 } }")
    List<Strategy> findBySuccessRateGreaterThan(BigDecimal successRate);

    @Query("{ 'active': true, 'marketType': ?0, 'tradeType': ?1 }")
    List<Strategy> findActiveByMarketTypeAndTradeType(String marketType,
                                                       String tradeType);
}