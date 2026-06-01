package stock_trading_engine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import stock_trading_engine.entity.Stock;

public interface StockRepository extends JpaRepository<Stock, Long> {

}