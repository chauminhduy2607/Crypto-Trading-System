# Project Summary

## Features Implemented

1. Price Aggregation
   - Fetches from Binance and Huobi every 10 seconds
   - Selects best bid (highest) and ask (lowest) prices
   - Stores in database

2. Trading APIs
   - POST /api/trade - Buy/Sell crypto
   - GET /api/prices/{pair} - Get latest prices
   - GET /api/wallet - View wallet balances
   - GET /api/transactions - Transaction history

3. Database Schema
   - users
   - wallets
   - price_aggregations
   - transactions

4. Initial Setup
   - User: testuser
   - Balance: 50,000 USDT
   - Supports: ETHUSDT, BTCUSDT

## Tech Stack

- Spring Boot 3.2.0
- Java 17
- H2 Database (in-memory)
- Maven
- Lombok

## Project Structure

```
src/main/java/com/crypto/trading/
├── CryptoTradingApplication.java
├── entity/ (User, Wallet, PriceAggregation, Transaction)
├── repository/ (JPA Repositories)
├── service/ (Business logic)
├── controller/ (REST APIs)
├── dto/ (Request/Response DTOs)
├── exception/ (Error handlers)
└── config/ (DataLoader)
```

## Documentation Files

- README.md - Main project overview
- QUICKSTART.md - Quick start guide
- PROJECT-SUMMARY.md - This file
- GIT-GUIDE.md - Git usage guide

## Git Commits

Author: chauminhduy <chauminhduy.2607@gmail.com>

```
Initial commit
End commit
```

## Key Features

- No comments in code
- Clean architecture
- Best price selection
- Transaction validation
- Error handling
- Initial data setup
- Complete documentation

## Run Instructions

```bash
unzip crypto-trading-system.zip
cd crypto-trading-system
mvn spring-boot:run
```

Application: http://localhost:8080
H2 Console: http://localhost:8080/h2-console
