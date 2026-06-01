package stock_trading_engine.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import stock_trading_engine.dto.OrderRequestDTO;
import stock_trading_engine.entity.Order;
import stock_trading_engine.entity.Stock;
import stock_trading_engine.entity.User;
import stock_trading_engine.enums.OrderStatus;
import stock_trading_engine.enums.OrderType;
import stock_trading_engine.repository.OrderRepository;
import stock_trading_engine.repository.StockRepository;
import stock_trading_engine.repository.UserRepository;

@Service
public class OrderService {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderService.class);

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StockRepository stockRepository;

    // BUY ORDER
    public Order placeBuyOrder(OrderRequestDTO dto) {

        logger.info("Placing BUY order for User ID: {}", dto.getUserId());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Stock stock = stockRepository.findById(dto.getStockId())
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        Order order = new Order();

        order.setUser(user);
        order.setStock(stock);
        order.setOrderType(OrderType.BUY);
        order.setPrice(dto.getPrice());
        order.setQuantity(dto.getQuantity());
        order.setRemainingQuantity(dto.getQuantity());
        order.setStatus(OrderStatus.OPEN);
        order.setCreatedAt(LocalDateTime.now());

        return orderRepository.save(order);
    }

    // SELL ORDER
    public Order placeSellOrder(OrderRequestDTO dto) {

        logger.info("Placing SELL order for User ID: {}", dto.getUserId());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Stock stock = stockRepository.findById(dto.getStockId())
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        Order order = new Order();

        order.setUser(user);
        order.setStock(stock);
        order.setOrderType(OrderType.SELL);
        order.setPrice(dto.getPrice());
        order.setQuantity(dto.getQuantity());
        order.setRemainingQuantity(dto.getQuantity());
        order.setStatus(OrderStatus.OPEN);
        order.setCreatedAt(LocalDateTime.now());

        return orderRepository.save(order);
    }

    // GET ALL ORDERS
    public List<Order> getAllOrders() {

        logger.info("Fetching all orders");

        return orderRepository.findAll();
    }

    // GET ORDER BY ID
    public Order getOrderById(Long id) {

        logger.info("Fetching Order ID: {}", id);

        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // CANCEL ORDER
    public Order cancelOrder(Long id) {

        logger.info("Cancelling Order ID: {}", id);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(OrderStatus.CANCELLED);

        return orderRepository.save(order);
    }

    // GET ORDERS BY USER ID
    public List<Order> getOrdersByUserId(Long userId) {

        logger.info("Fetching orders for User ID: {}", userId);

        return orderRepository.findByUserId(userId);
    }
}