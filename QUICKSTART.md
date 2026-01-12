# Quick Start Guide

## Extract and Run

```bash
unzip crypto-trading-system.zip
cd crypto-trading-system
mvn spring-boot:run
```

## Test APIs

### Get ETH Price
```bash
curl http://localhost:8080/api/prices/ETHUSDT
```

### Check Wallet
```bash
curl http://localhost:8080/api/wallet -H "X-User-Id: testuser"
```

### Buy 0.5 ETH
```bash
curl -X POST http://localhost:8080/api/trade \
  -H "X-User-Id: testuser" \
  -H "Content-Type: application/json" \
  -d '{"tradingPair":"ETHUSDT","type":"BUY","quantity":0.5}'
```

### View Transactions
```bash
curl http://localhost:8080/api/transactions -H "X-User-Id: testuser"
```

## H2 Console

http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:cryptodb
- Username: sa
- Password: (empty)

## Git History

```bash
git log --oneline
```

Committed by: chauminhduy <chauminhduy.2607@gmail.com>
