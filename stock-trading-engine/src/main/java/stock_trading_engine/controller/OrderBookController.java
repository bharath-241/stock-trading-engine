package stock_trading_engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import stock_trading_engine.dto.OrderBookDTO;
import stock_trading_engine.service.OrderBookService;

@RestController
@RequestMapping("/orderbook")
public class OrderBookController {

    @Autowired
    private OrderBookService orderBookService;

    @GetMapping("/{symbol}")
    public OrderBookDTO getOrderBook(
            @PathVariable String symbol) {

        return orderBookService.getOrderBook(symbol);
    }
}