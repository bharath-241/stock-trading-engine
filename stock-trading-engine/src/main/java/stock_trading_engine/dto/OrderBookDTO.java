package stock_trading_engine.dto;

import java.util.List;

import stock_trading_engine.entity.Order;

public class OrderBookDTO {

    private List<Order> buyOrders;

    private List<Order> sellOrders;

    public OrderBookDTO() {
    }

    public OrderBookDTO(List<Order> buyOrders, List<Order> sellOrders) {
        this.buyOrders = buyOrders;
        this.sellOrders = sellOrders;
    }

    public List<Order> getBuyOrders() {
        return buyOrders;
    }

    public void setBuyOrders(List<Order> buyOrders) {
        this.buyOrders = buyOrders;
    }

    public List<Order> getSellOrders() {
        return sellOrders;
    }

    public void setSellOrders(List<Order> sellOrders) {
        this.sellOrders = sellOrders;
    }
}