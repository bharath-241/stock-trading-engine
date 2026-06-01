package stock_trading_engine.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import stock_trading_engine.entity.Trade;
import stock_trading_engine.repository.TradeRepository;

@Service
public class TradeService {

    @Autowired
    private TradeRepository tradeRepository;

    public List<Trade> getTradesByStockSymbol(String symbol) {
        return tradeRepository.findByBuyOrderStockSymbol(symbol);
    }
}