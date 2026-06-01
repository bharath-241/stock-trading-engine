package stock_trading_engine.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import stock_trading_engine.dto.StockRequestDTO;
import stock_trading_engine.entity.Stock;
import stock_trading_engine.repository.StockRepository;

@Service
public class StockService {

    private static final Logger logger =
            LoggerFactory.getLogger(StockService.class);

    @Autowired
    private StockRepository stockRepository;

    // ADD STOCK
    public Stock addStock(StockRequestDTO dto) {

        logger.info("Adding stock: {}", dto.getSymbol());

        Stock stock = new Stock();

        stock.setSymbol(dto.getSymbol());
        stock.setCompanyName(dto.getCompanyName());

        return stockRepository.save(stock);
    }

    // GET ALL STOCKS
    public List<Stock> getAllStocks() {

        logger.info("Fetching all stocks");

        return stockRepository.findAll();
    }
}