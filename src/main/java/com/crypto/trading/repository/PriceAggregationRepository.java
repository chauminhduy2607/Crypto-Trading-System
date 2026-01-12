package com.crypto.trading.repository;

import com.crypto.trading.entity.PriceAggregation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PriceAggregationRepository extends JpaRepository<PriceAggregation, Long> {
    
    @Query("SELECT p FROM PriceAggregation p WHERE p.tradingPair = :tradingPair ORDER BY p.createdAt DESC LIMIT 1")
    Optional<PriceAggregation> findLatestByTradingPair(@Param("tradingPair") String tradingPair);
}
