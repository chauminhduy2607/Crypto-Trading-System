package com.crypto.trading.service;

import com.crypto.trading.dto.TradeRequest;
import com.crypto.trading.entity.PriceAggregation;
import com.crypto.trading.entity.Transaction;
import com.crypto.trading.entity.User;
import com.crypto.trading.entity.Wallet;
import com.crypto.trading.repository.TransactionRepository;
import com.crypto.trading.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
@Slf4j
public class TradingService {
    
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final PriceAggregationService priceAggregationService;
    
    @Transactional
    public Transaction executeTrade(User user, TradeRequest request) {
        PriceAggregation priceAggregation = priceAggregationService.getLatestPrice(request.getTradingPair())
                .orElseThrow(() -> new RuntimeException("Price not available for " + request.getTradingPair()));
        
        String cryptoCurrency = request.getTradingPair().replace("USDT", "");
        
        BigDecimal price;
        BigDecimal totalAmount;
        
        if (request.getType() == Transaction.TransactionType.BUY) {
            price = priceAggregation.getAskPrice();
            totalAmount = request.getQuantity().multiply(price).setScale(8, RoundingMode.HALF_UP);
            
            Wallet usdtWallet = getOrCreateWallet(user, "USDT");
            if (usdtWallet.getBalance().compareTo(totalAmount) < 0) {
                throw new RuntimeException("Insufficient USDT balance");
            }
            
            usdtWallet.setBalance(usdtWallet.getBalance().subtract(totalAmount));
            walletRepository.save(usdtWallet);
            
            Wallet cryptoWallet = getOrCreateWallet(user, cryptoCurrency);
            cryptoWallet.setBalance(cryptoWallet.getBalance().add(request.getQuantity()));
            walletRepository.save(cryptoWallet);
            
        } else {
            price = priceAggregation.getBidPrice();
            totalAmount = request.getQuantity().multiply(price).setScale(8, RoundingMode.HALF_UP);
            
            Wallet cryptoWallet = getOrCreateWallet(user, cryptoCurrency);
            if (cryptoWallet.getBalance().compareTo(request.getQuantity()) < 0) {
                throw new RuntimeException("Insufficient " + cryptoCurrency + " balance");
            }
            
            cryptoWallet.setBalance(cryptoWallet.getBalance().subtract(request.getQuantity()));
            walletRepository.save(cryptoWallet);
            
            Wallet usdtWallet = getOrCreateWallet(user, "USDT");
            usdtWallet.setBalance(usdtWallet.getBalance().add(totalAmount));
            walletRepository.save(usdtWallet);
        }
        
        Transaction transaction = new Transaction();
        transaction.setUser(user);
        transaction.setTradingPair(request.getTradingPair());
        transaction.setType(request.getType());
        transaction.setQuantity(request.getQuantity());
        transaction.setPrice(price);
        transaction.setTotalAmount(totalAmount);
        
        return transactionRepository.save(transaction);
    }
    
    private Wallet getOrCreateWallet(User user, String currency) {
        return walletRepository.findByUserAndCurrency(user, currency)
                .orElseGet(() -> {
                    Wallet wallet = new Wallet();
                    wallet.setUser(user);
                    wallet.setCurrency(currency);
                    wallet.setBalance(BigDecimal.ZERO);
                    return walletRepository.save(wallet);
                });
    }
}
