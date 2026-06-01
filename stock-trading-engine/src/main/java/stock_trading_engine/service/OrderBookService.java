package stock_trading_engine.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import stock_trading_engine.dto.OrderBookDTO;
import stock_trading_engine.entity.Order;
import stock_trading_engine.enums.OrderStatus;
import stock_trading_engine.enums.OrderType;
import stock_trading_engine.repository.OrderRepository;

@Service
public class OrderBookService {

    @Autowired
    private OrderRepository orderRepository;

    public OrderBookDTO getOrderBook(String symbol) {

        List<Order> buyOrders =
                orderRepository.findByStockSymbolAndOrderTypeAndStatusOrderByPriceDesc(
                        symbol,
                        OrderType.BUY,
                        OrderStatus.OPEN);

        List<Order> sellOrders =
                orderRepository.findByStockSymbolAndOrderTypeAndStatusOrderByPriceAsc(
                        symbol,
                        OrderType.SELL,
                        OrderStatus.OPEN);

        return new OrderBookDTO(buyOrders, sellOrders);
    }
}