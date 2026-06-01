package stock_trading_engine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import stock_trading_engine.dto.StockRequestDTO;
import stock_trading_engine.entity.Stock;
import stock_trading_engine.service.StockService;

@RestController
@RequestMapping("/stocks")
@Validated
public class StockController {

    @Autowired
    private StockService stockService;

    // ADD STOCK API
    @PostMapping
    public Stock addStock(@Valid @RequestBody StockRequestDTO dto) {
        return stockService.addStock(dto);
    }

    // GET ALL STOCKS API
    @GetMapping
    public List<Stock> getAllStocks() {
        return stockService.getAllStocks();
    }
}