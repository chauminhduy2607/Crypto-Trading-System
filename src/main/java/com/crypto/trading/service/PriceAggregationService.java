package com.crypto.trading.service;

import com.crypto.trading.entity.PriceAggregation;
import com.crypto.trading.repository.PriceAggregationRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class PriceAggregationService {
    
    private final PriceAggregationRepository priceAggregationRepository;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    private static final String BINANCE_URL = "https://api.binance.com/api/v3/ticker/bookTicker";
    private static final String HUOBI_URL = "https://api.huobi.pro/market/tickers";
    
    @Scheduled(fixedDelay = 10000)
    public void aggregatePrices() {
        log.info("Starting price aggregation...");
        
        try {
            Map<String, PriceData> binancePrices = fetchBinancePrices();
            Map<String, PriceData> huobiPrices = fetchHuobiPrices();
            
            aggregateAndSave("ETHUSDT", binancePrices.get("ETHUSDT"), huobiPrices.get("ethusdt"));
            aggregateAndSave("BTCUSDT", binancePrices.get("BTCUSDT"), huobiPrices.get("btcusdt"));
            
            log.info("Price aggregation completed successfully");
        } catch (Exception e) {
            log.error("Error during price aggregation: ", e);
        }
    }
    
    private Map<String, PriceData> fetchBinancePrices() {
        Map<String, PriceData> prices = new HashMap<>();
        try {
            String response = restTemplate.getForObject(BINANCE_URL, String.class);
            JsonNode jsonArray = objectMapper.readTree(response);
            
            for (JsonNode node : jsonArray) {
                String symbol = node.get("symbol").asText();
                if ("ETHUSDT".equals(symbol) || "BTCUSDT".equals(symbol)) {
                    PriceData priceData = new PriceData();
                    priceData.bidPrice = new BigDecimal(node.get("bidPrice").asText());
                    priceData.askPrice = new BigDecimal(node.get("askPrice").asText());
                    prices.put(symbol, priceData);
                }
            }
            log.info("Fetched Binance prices: {}", prices);
        } catch (Exception e) {
            log.error("Error fetching Binance prices: ", e);
        }
        return prices;
    }
    
    private Map<String, PriceData> fetchHuobiPrices() {
        Map<String, PriceData> prices = new HashMap<>();
        try {
            String response = restTemplate.getForObject(HUOBI_URL, String.class);
            JsonNode root = objectMapper.readTree(response);
            JsonNode dataArray = root.get("data");
            
            for (JsonNode node : dataArray) {
                String symbol = node.get("symbol").asText();
                if ("ethusdt".equals(symbol) || "btcusdt".equals(symbol)) {
                    PriceData priceData = new PriceData();
                    priceData.bidPrice = new BigDecimal(node.get("bid").asText());
                    priceData.askPrice = new BigDecimal(node.get("ask").asText());
                    prices.put(symbol, priceData);
                }
            }
            log.info("Fetched Huobi prices: {}", prices);
        } catch (Exception e) {
            log.error("Error fetching Huobi prices: ", e);
        }
        return prices;
    }
    
    private void aggregateAndSave(String tradingPair, PriceData binance, PriceData huobi) {
        if (binance == null || huobi == null) {
            log.warn("Missing price data for {}", tradingPair);
            return;
        }
        
        BigDecimal bestBid;
        String bidSource;
        if (binance.bidPrice.compareTo(huobi.bidPrice) >= 0) {
            bestBid = binance.bidPrice;
            bidSource = "BINANCE";
        } else {
            bestBid = huobi.bidPrice;
            bidSource = "HUOBI";
        }
        
        BigDecimal bestAsk;
        String askSource;
        if (binance.askPrice.compareTo(huobi.askPrice) <= 0) {
            bestAsk = binance.askPrice;
            askSource = "BINANCE";
        } else {
            bestAsk = huobi.askPrice;
            askSource = "HUOBI";
        }
        
        PriceAggregation priceAggregation = new PriceAggregation();
        priceAggregation.setTradingPair(tradingPair);
        priceAggregation.setBidPrice(bestBid);
        priceAggregation.setAskPrice(bestAsk);
        priceAggregation.setBidSource(bidSource);
        priceAggregation.setAskSource(askSource);
        
        priceAggregationRepository.save(priceAggregation);
        log.info("Saved aggregated price for {}: bid={} ({}), ask={} ({})", 
                tradingPair, bestBid, bidSource, bestAsk, askSource);
    }
    
    public Optional<PriceAggregation> getLatestPrice(String tradingPair) {
        return priceAggregationRepository.findLatestByTradingPair(tradingPair);
    }
    
    private static class PriceData {
        BigDecimal bidPrice;
        BigDecimal askPrice;
    }
}
