package com.binaryoptions.repository;

import com.binaryoptions.model.Click;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ClickRepository extends MongoRepository<Click, String> {

    List<Click> findByAffiliateLinkId(String affiliateLinkId);

    List<Click> findByUserId(String userId);

    List<Click> findByIpAddress(String ipAddress);

    List<Click> findByCountry(String country);

    List<Click> findByConverted(boolean converted);

    List<Click> findByClickedAtBetween(LocalDateTime from, LocalDateTime to);

    List<Click> findByAffiliateLinkIdAndConverted(String affiliateLinkId,
                                                   boolean converted);

    long countByAffiliateLinkId(String affiliateLinkId);

    long countByUserId(String userId);

    long countByConverted(boolean converted);

    @Query("{ 'affiliateLinkId': ?0, 'clickedAt': { $gte: ?1, $lte: ?2 } }")
    List<Click> findByAffiliateLinkIdAndDateRange(String affiliateLinkId,
                                                   LocalDateTime from,
                                                   LocalDateTime to);

    @Query("{ 'ipAddress': ?0, 'affiliateLinkId': ?1 }")
    List<Click> findByIpAddressAndAffiliateLinkId(String ipAddress,
                                                   String affiliateLinkId);

    @Query("{ 'country': ?0, 'converted': true }")
    List<Click> findConvertedByCountry(String country);
}