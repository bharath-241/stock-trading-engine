package stock_trading_engine.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TradeHistoryDTO {

    private Long tradeId;
    private String stockSymbol;
    private BigDecimal price;
    private Integer quantity;
    private LocalDateTime executedAt;

    public TradeHistoryDTO() {
    }

    public TradeHistoryDTO(Long tradeId,
                           String stockSymbol,
                           BigDecimal price,
                           Integer quantity,
                           LocalDateTime executedAt) {

        this.tradeId = tradeId;
        this.stockSymbol = stockSymbol;
        this.price = price;
        this.quantity = quantity;
        this.executedAt = executedAt;
    }

    public Long getTradeId() {
        return tradeId;
    }

    public void setTradeId(Long tradeId) {
        this.tradeId = tradeId;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getExecutedAt() {
        return executedAt;
    }

    public void setExecutedAt(LocalDateTime executedAt) {
        this.executedAt = executedAt;
    }
}