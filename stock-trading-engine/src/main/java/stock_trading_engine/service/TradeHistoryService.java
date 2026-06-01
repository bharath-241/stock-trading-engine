package stock_trading_engine.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import stock_trading_engine.dto.TradeHistoryDTO;
import stock_trading_engine.entity.Trade;
import stock_trading_engine.repository.TradeRepository;

@Service
public class TradeHistoryService {

    @Autowired
    private TradeRepository tradeRepository;

    public List<TradeHistoryDTO> getTradeHistory() {

        List<Trade> trades = tradeRepository.findAll();

        List<TradeHistoryDTO> response = new ArrayList<>();

        for (Trade trade : trades) {

            TradeHistoryDTO dto = new TradeHistoryDTO(
                    trade.getId(),
                    trade.getBuyOrder().getStock().getSymbol(),
                    trade.getPrice(),
                    trade.getQuantity(),
                    trade.getExecutedAt());

            response.add(dto);
        }

        return response;
    }
}