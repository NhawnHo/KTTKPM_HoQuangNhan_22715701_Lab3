package fit.se.observer;

import java.util.ArrayList;
import java.util.List;

public class StockMarket implements Subject {
    private String stockName;
    private double price;
    private List<Observer> observers = new ArrayList<>();

    public StockMarket(String stockName, double initialPrice) {
        this.stockName = stockName;
        this.price = initialPrice;
        System.out.println("[StockMarket] Created: " + stockName + " @ " + initialPrice);
    }

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String event, Object data) {
        for (Observer o : observers) {
            o.update(event, data);
        }
    }

    public void setPrice(double newPrice) {
        double oldPrice = this.price;
        this.price = newPrice;
        double change = newPrice - oldPrice;
        String direction = change >= 0 ? "▲" : "▼";
        System.out.println("\n[StockMarket] " + stockName
                + ": " + oldPrice + " → " + newPrice
                + "  " + direction + " " + String.format("%.2f", Math.abs(change)));
        notifyObservers("PRICE_CHANGED",
                stockName + " is now " + newPrice + " (" + direction + String.format("%.2f", Math.abs(change)) + ")");
    }

    public String getStockName() { return stockName; }
    public double getPrice()     { return price; }
}
