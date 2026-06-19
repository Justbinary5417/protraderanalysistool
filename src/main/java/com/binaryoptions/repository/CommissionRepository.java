package com.binaryoptions.repository;

import com.binaryoptions.model.Commission;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CommissionRepository extends MongoRepository<Commission, String> {

    List<Commission> findByUserId(String userId);

    List<Commission> findByAffiliateLinkId(String affiliateLinkId);

    List<Commission> findByStatus(String status);

    List<Commission> findByUserIdAndStatus(String userId, String status);

    List<Commission> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);

    List<Commission> findByTradeId(String tradeId);

    long countByUserId(String userId);

    long countByStatus(String status);

    @Query("{ 'userId': ?0, 'status': 'PAID' }")
    List<Commission> findPaidCommissionsByUserId(String userId);

    @Query("{ 'userId': ?0, 'status': 'PENDING' }")
    List<Commission> findPendingCommissionsByUserId(String userId);

    @Query(value = "{ 'userId': ?0 }", fields = "{ 'amount': 1 }")
    List<Commission> findAmountsByUserId(String userId);

    // ✅ Fixed - Double instead of BigDecimal (Java 21 compatibility)
    @Aggregation(pipeline = {
        "{ '$match': { 'userId': ?0 } }",
        "{ '$group': { '_id': null, 'total': { '$sum': '$amount' } } }",
        "{ '$project': { '_id': 0, 'total': 1 } }"
    })
    Double sumByUserId(String userId);
}