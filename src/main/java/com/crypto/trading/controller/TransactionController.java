package com.crypto.trading.controller;

import com.crypto.trading.dto.ApiResponse;
import com.crypto.trading.dto.TransactionResponse;
import com.crypto.trading.entity.User;
import com.crypto.trading.service.TransactionService;
import com.crypto.trading.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {
    
    private final TransactionService transactionService;
    private final UserService userService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> getTransactionHistory(
            @RequestHeader("X-User-Id") String username) {
        
        User user = userService.getUserByUsername(username);
        List<TransactionResponse> transactions = transactionService.getUserTransactions(user);
        
        return ResponseEntity.ok(ApiResponse.success(transactions));
    }
}
