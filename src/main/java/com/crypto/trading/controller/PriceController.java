package com.crypto.trading.controller;

import com.crypto.trading.dto.ApiResponse;
import com.crypto.trading.dto.PriceResponse;
import com.crypto.trading.entity.PriceAggregation;
import com.crypto.trading.service.PriceAggregationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prices")
@RequiredArgsConstructor
public class PriceController {
    
    private final PriceAggregationService priceAggregationService;
    
    @GetMapping("/{tradingPair}")
    public ResponseEntity<ApiResponse<PriceResponse>> getLatestPrice(@PathVariable String tradingPair) {
        
        PriceAggregation priceAggregation = priceAggregationService.getLatestPrice(tradingPair)
                .orElseThrow(() -> new RuntimeException("Price not available for " + tradingPair));
        
        PriceResponse response = new PriceResponse(
                priceAggregation.getTradingPair(),
                priceAggregation.getBidPrice(),
                priceAggregation.getAskPrice(),
                priceAggregation.getBidSource(),
                priceAggregation.getAskSource(),
                priceAggregation.getCreatedAt()
        );
        
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
