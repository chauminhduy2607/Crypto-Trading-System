# Crypto Trading System

Crypto trading system built with Spring Boot and H2 Database.

## Features

- Price aggregation from Binance and Huobi every 10 seconds
- Buy/Sell ETHUSDT and BTCUSDT trading pairs
- Wallet management (USDT, ETH, BTC)
- Transaction history

## Tech Stack

- Spring Boot 3.2.0
- Java 17
- H2 Database (in-memory)
- Maven

## Quick Start

```bash
mvn clean install
mvn spring-boot:run
```

Application runs at: http://localhost:8080

## API Endpoints

- GET /api/prices/{pair} - Get latest aggregated price
- POST /api/trade - Execute trade (Header: X-User-Id)
- GET /api/wallet - Get wallet balances (Header: X-User-Id)
- GET /api/transactions - Get transaction history (Header: X-User-Id)

## H2 Console

http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:cryptodb
- Username: sa
- Password: (empty)

## Default User

Username: testuser
Initial Balance: 50,000 USDT
