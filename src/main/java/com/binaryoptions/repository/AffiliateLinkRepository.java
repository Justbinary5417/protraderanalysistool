package com.binaryoptions.repository;

import com.binaryoptions.model.AffiliateLink;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AffiliateLinkRepository extends MongoRepository<AffiliateLink, String> {

    Optional<AffiliateLink> findByCode(String code);

    boolean existsByCode(String code);

    List<AffiliateLink> findByUserId(String userId);

    List<AffiliateLink> findByActive(boolean active);

    List<AffiliateLink> findByUserIdAndActive(String userId, boolean active);

    List<AffiliateLink> findByPlatform(String platform);

    @Query("{ 'userId': ?0, 'platform': ?1 }")
    List<AffiliateLink> findByUserIdAndPlatform(String userId, String platform);

    @Query("{ 'clickCount': { $gt: ?0 } }")
    List<AffiliateLink> findByClickCountGreaterThan(long clickCount);

    long countByUserId(String userId);

    long countByActive(boolean active);
}