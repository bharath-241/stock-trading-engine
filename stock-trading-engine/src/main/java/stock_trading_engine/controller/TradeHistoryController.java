package stock_trading_engine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import stock_trading_engine.dto.TradeHistoryDTO;
import stock_trading_engine.service.TradeHistoryService;

@RestController
@RequestMapping("/trade-history")
public class TradeHistoryController {

    @Autowired
    private TradeHistoryService tradeHistoryService;

    @GetMapping
    public List<TradeHistoryDTO> getTradeHistory() {
        return tradeHistoryService.getTradeHistory();
    }
}