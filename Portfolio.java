import java.util.HashMap;

public class Portfolio {
    private HashMap<String, Integer> holdings = new HashMap<>();
    private double balance;

    public Portfolio(double balance) {
        this.balance = balance;
    }

    public void buyStock(String symbol, int quantity, double price) {
        double cost = quantity * price;

        if(cost <= balance) {
            balance -= cost;
            holdings.put(symbol,
                    holdings.getOrDefault(symbol, 0) + quantity);

            System.out.println("Stock Purchased Successfully!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void sellStock(String symbol, int quantity, double price) {

        if(holdings.containsKey(symbol) 
 && holdings.get(symbol) >= quantity) {

            holdings.put(symbol,
                    holdings.get(symbol) - quantity);

            balance += quantity * price;

            System.out.println("Stock Sold Successfully!");
        } else {
            System.out.println("Not enough shares!");
        }
    }

    public void displayPortfolio() {

        System.out.println("\nPortfolio");

        for(String stock : holdings.keySet()) {
            System.out.println(stock + " : "
                    + holdings.get(stock) + " shares");
        }

        System.out.println("Balance: ₹" + balance);
    }
}