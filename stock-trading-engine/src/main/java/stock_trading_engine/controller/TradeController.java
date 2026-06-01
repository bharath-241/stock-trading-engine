package stock_trading_engine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import stock_trading_engine.entity.Trade;
import stock_trading_engine.service.TradeService;

@RestController
@RequestMapping("/trades")
public class TradeController {

    @Autowired
    private TradeService tradeService;

    @GetMapping("/stock/{symbol}")
    public List<Trade> getTradesByStockSymbol(
            @PathVariable String symbol) {

        return tradeService.getTradesByStockSymbol(symbol);
    }
}