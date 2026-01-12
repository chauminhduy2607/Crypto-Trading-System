package com.crypto.trading.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "price_aggregations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PriceAggregation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String tradingPair;
    
    @Column(nullable = false, precision = 18, scale = 8)
    private BigDecimal bidPrice;
    
    @Column(nullable = false, precision = 18, scale = 8)
    private BigDecimal askPrice;
    
    @Column(nullable = false)
    private String bidSource;
    
    @Column(nullable = false)
    private String askSource;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
