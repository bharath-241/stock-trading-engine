package stock_trading_engine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import stock_trading_engine.dto.OrderRequestDTO;
import stock_trading_engine.entity.Order;
import stock_trading_engine.service.OrderService;

@RestController
@RequestMapping("/orders")
@Validated
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/buy")
    public Order placeBuyOrder(@Valid @RequestBody OrderRequestDTO dto) {
        return orderService.placeBuyOrder(dto);
    }

    @PostMapping("/sell")
    public Order placeSellOrder(@Valid @RequestBody OrderRequestDTO dto) {
        return orderService.placeSellOrder(dto);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @DeleteMapping("/{id}")
    public Order cancelOrder(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUserId(@PathVariable Long userId) {
        return orderService.getOrdersByUserId(userId);
    }
}