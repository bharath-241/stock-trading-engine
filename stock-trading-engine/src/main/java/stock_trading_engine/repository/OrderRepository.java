package stock_trading_engine.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import stock_trading_engine.entity.Order;
import stock_trading_engine.enums.OrderStatus;
import stock_trading_engine.enums.OrderType;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserId(Long userId);

    List<Order> findByStockIdAndOrderTypeAndPriceAndStatusOrderByCreatedAtAsc(
            Long stockId,
            OrderType orderType,
            BigDecimal price,
            OrderStatus status);

    List<Order> findByStockSymbolAndOrderTypeAndStatusOrderByPriceDesc(
            String symbol,
            OrderType orderType,
            OrderStatus status);

    List<Order> findByStockSymbolAndOrderTypeAndStatusOrderByPriceAsc(
            String symbol,
            OrderType orderType,
            OrderStatus status);
}