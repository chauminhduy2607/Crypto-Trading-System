package com.crypto.trading.controller;

import com.crypto.trading.dto.ApiResponse;
import com.crypto.trading.dto.WalletResponse;
import com.crypto.trading.entity.User;
import com.crypto.trading.service.UserService;
import com.crypto.trading.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
public class WalletController {
    
    private final WalletService walletService;
    private final UserService userService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<WalletResponse>>> getWalletBalance(
            @RequestHeader("X-User-Id") String username) {
        
        User user = userService.getUserByUsername(username);
        List<WalletResponse> wallets = walletService.getUserWallets(user);
        
        return ResponseEntity.ok(ApiResponse.success(wallets));
    }
}
