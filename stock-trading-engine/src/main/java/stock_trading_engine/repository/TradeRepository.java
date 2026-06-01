package stock_trading_engine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import stock_trading_engine.entity.Trade;

public interface TradeRepository extends JpaRepository<Trade, Long> {

    List<Trade> findByBuyOrderStockSymbol(String symbol);

}