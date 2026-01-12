package com.crypto.trading.service;

import com.crypto.trading.dto.WalletResponse;
import com.crypto.trading.entity.User;
import com.crypto.trading.entity.Wallet;
import com.crypto.trading.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WalletService {
    
    private final WalletRepository walletRepository;
    
    public List<WalletResponse> getUserWallets(User user) {
        List<Wallet> wallets = walletRepository.findByUser(user);
        return wallets.stream()
                .map(wallet -> new WalletResponse(wallet.getCurrency(), wallet.getBalance()))
                .collect(Collectors.toList());
    }
}
