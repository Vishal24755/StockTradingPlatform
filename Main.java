import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TradingPlatform market =
                new TradingPlatform();

        Portfolio portfolio =
                new Portfolio(100000);

        while(true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");

            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Choose Option: ");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    market.displayMarketData();
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next();

                    System.out.print("Quantity: ");
                    int buyQty = sc.nextInt();

                    Stock buyStock =
                            market.getStock(buySymbol);

                    if(buyStock != null) {

                        portfolio.buyStock(
                                buySymbol,
                                buyQty,
                                buyStock.getPrice());
                    } else {
                        System.out.println("Stock Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next();

                    System.out.print("Quantity: ");
                    int sellQty = sc.nextInt();

                    Stock sellStock =
                            market.getStock(sellSymbol);

                    if(sellStock != null) {

                        portfolio.sellStock(
                                sellSymbol,
                                sellQty,
                                sellStock.getPrice());
                    }
                    break;

                case 4:
                    portfolio.displayPortfolio();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}