import java.util.ArrayList;
import java.util.List;

interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers(double oldPrice, double newPrice);
}

interface Observer {
    void update(Subject s, double oldPrice, double newPrice);
}

class Stock implements Subject {
    private final String symbol;
    private double price;

    private final List<Observer> observers;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
        this.observers = new ArrayList<>();
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        double oldPrice = this.price;
        this.price = price;
        notifyObservers(oldPrice, price);
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(double oldPrice, double newPrice) {
        for (Observer observer : observers) {
            observer.update(this, oldPrice, newPrice);
        }
    }
}

class StockMarket {
    private final List<Stock> stocks;

    public StockMarket() {
        stocks = new ArrayList<>();
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public void removeStock(Stock stock) {
        stocks.remove(stock);
    }

    public void updateStockPrice(String symbol, double newPrice) {
        for (Stock stock : stocks) {
            if (stock.getSymbol().equals(symbol)) {
                stock.setPrice(newPrice);
                return;
            }
        }
    }
}

class StockObserver implements Observer {
    private final String name;

    public StockObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(Subject s, double oldPrice, double newPrice) {
        System.out.println("StockObserver " + name + " has received an update for " + ((Stock) s).getSymbol() +
                " stock. Old price: " + oldPrice + ", New price: " + newPrice);
    }
}

public class Main{
    public static void main(String[] args) {
        StockMarket market = new StockMarket();

        Stock apple = new Stock("AAPL", 150.0);
        Stock microsoft = new Stock("MSFT", 250.0);

        StockObserver observer1 = new StockObserver("Observer 1");
        StockObserver observer2 = new StockObserver("Observer 2");

        apple.registerObserver(observer1);
        apple.registerObserver(observer2);
        microsoft.registerObserver(observer1);

        market.addStock(apple);
        market.addStock(microsoft);

        market.updateStockPrice("AAPL", 155.0);
        market.updateStockPrice("MSFT", 255.0);

        apple.removeObserver(observer2);

        market.updateStockPrice("AAPL", 160.0);
        market.updateStockPrice("MSFT", 260.0);
    }
}
