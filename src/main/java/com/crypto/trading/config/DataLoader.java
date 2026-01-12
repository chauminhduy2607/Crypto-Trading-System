package com.crypto.trading.config;

import com.crypto.trading.entity.User;
import com.crypto.trading.entity.Wallet;
import com.crypto.trading.repository.UserRepository;
import com.crypto.trading.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    
    @Override
    public void run(String... args) {
        log.info("Initializing data...");
        
        User user = new User();
        user.setUsername("testuser");
        user = userRepository.save(user);
        log.info("Created user: {}", user.getUsername());
        
        Wallet usdtWallet = new Wallet();
        usdtWallet.setUser(user);
        usdtWallet.setCurrency("USDT");
        usdtWallet.setBalance(new BigDecimal("50000.00000000"));
        walletRepository.save(usdtWallet);
        log.info("Created USDT wallet with balance: 50000");
        
        Wallet ethWallet = new Wallet();
        ethWallet.setUser(user);
        ethWallet.setCurrency("ETH");
        ethWallet.setBalance(BigDecimal.ZERO);
        walletRepository.save(ethWallet);
        log.info("Created ETH wallet with balance: 0");
        
        Wallet btcWallet = new Wallet();
        btcWallet.setUser(user);
        btcWallet.setCurrency("BTC");
        btcWallet.setBalance(BigDecimal.ZERO);
        walletRepository.save(btcWallet);
        log.info("Created BTC wallet with balance: 0");
        
        log.info("Data initialization completed");
    }
}
