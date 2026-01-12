package com.crypto.trading.controller;

import com.crypto.trading.dto.ApiResponse;
import com.crypto.trading.dto.TradeRequest;
import com.crypto.trading.dto.TransactionResponse;
import com.crypto.trading.entity.Transaction;
import com.crypto.trading.entity.User;
import com.crypto.trading.service.TradingService;
import com.crypto.trading.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trade")
@RequiredArgsConstructor
public class TradingController {
    
    private final TradingService tradingService;
    private final UserService userService;
    
    @PostMapping
    public ResponseEntity<ApiResponse<TransactionResponse>> executeTrade(
            @RequestHeader("X-User-Id") String username,
            @Valid @RequestBody TradeRequest request) {
        
        User user = userService.getUserByUsername(username);
        Transaction transaction = tradingService.executeTrade(user, request);
        
        TransactionResponse response = new TransactionResponse(
                transaction.getId(),
                transaction.getTradingPair(),
                transaction.getType(),
                transaction.getQuantity(),
                transaction.getPrice(),
                transaction.getTotalAmount(),
                transaction.getCreatedAt()
        );
        
        return ResponseEntity.ok(ApiResponse.success("Trade executed successfully", response));
    }
}
