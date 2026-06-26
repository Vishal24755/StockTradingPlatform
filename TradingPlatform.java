import java.util.ArrayList;

public class TradingPlatform {

    private ArrayList<Stock> marketStocks =
            new ArrayList<>();

    public TradingPlatform() {

        marketStocks.add(
                new Stock("TCS", 3800));

        marketStocks.add(
                new Stock("INFY", 1500));

        marketStocks.add(
                new Stock("RELIANCE", 2900));
    }

    public void displayMarketData() {

        System.out.println("\nMarket Data");

        for(Stock stock : marketStocks) {
            System.out.println(
                    stock.getSymbol()
                    + " : ₹"
                    + stock.getPrice());
        }
    }

    public Stock getStock(String symbol) {

        for(Stock stock : marketStocks) {
  if(stock.getSymbol()
                    .equalsIgnoreCase(symbol)) {

                return stock;
            }
        }

        return null;
    }
}