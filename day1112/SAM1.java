package day1112;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

abstract class StockAccountManagementInter {
    abstract double valueOf();
    abstract void buy(int noOfShares, String symbol);
    abstract void sell(int noOfShares, String symbol);
    abstract void save(String filename);
    abstract void printReport();
}

class CompanyShares {
    private String symbol;
    private int noOfShares;
    private String transactionDateTime;
    public CompanyShares(String symbol, int noOfShares, String transactionDateTime) {
        this.symbol = symbol;
        this.noOfShares = noOfShares;
        this.transactionDateTime = transactionDateTime;
    }
    public String getSymbol() {
        return symbol;
    }
    public int getNoOfShares() {
        return noOfShares;
    }
    public void setNoOfShares(int noOfShares) {
        this.noOfShares = noOfShares;
    }
    public String getTransactionDateTime() {
        return transactionDateTime;
    }
    public void setTransactionDateTime(String transactionDateTime) {
        this.transactionDateTime = transactionDateTime;
    }
    @Override
    public String toString() {
        return "Symbol = " + symbol +", Shares = " + noOfShares +", Transaction Time = " + transactionDateTime;
    }
}

class StockAccountManagementImp extends StockAccountManagementInter {
    private ArrayList<CompanyShares> sharesList = new ArrayList<>();
    @Override
    public double valueOf() {
        int totalShares = 0;
        for (CompanyShares cs : sharesList) {
            totalShares += cs.getNoOfShares();
        }
        return totalShares;
    }

    @Override
    public void buy(int noOfShares, String symbol) {
        for (CompanyShares cs : sharesList) {
            if (cs.getSymbol().equalsIgnoreCase(symbol)) {
                cs.setNoOfShares(cs.getNoOfShares() + noOfShares);
                cs.setTransactionDateTime(LocalDateTime.now().toString());
                System.out.println("Shares Updated Successfully");
                return;
            }
        }
        CompanyShares company = new CompanyShares(symbol,noOfShares,LocalDateTime.now().toString());
        sharesList.add(company);
        System.out.println("Shares Purchased Successfully");
    }
    @Override
    public void sell(int noOfShares, String symbol) {
        for (CompanyShares cs : sharesList) {
            if (cs.getSymbol().equalsIgnoreCase(symbol)) {
                if (cs.getNoOfShares() >= noOfShares) {
                    cs.setNoOfShares(cs.getNoOfShares() - noOfShares);
                    cs.setTransactionDateTime(LocalDateTime.now().toString());
                    System.out.println("Shares Sold Successfully");
                } else {
                    System.out.println("Not Enough Shares");
                }
                return;
            }
        }
        System.out.println("Stock Not Found");
    }
    @Override
    public void save(String filename) {
        System.out.println("Data Saved Into : " + filename);
    }
    @Override
    public void printReport() {
        System.out.println("========== STOCK REPORT ==========");
        if (sharesList.isEmpty()) {
            System.out.println("No Stocks Available");
            return;
        }
        for (CompanyShares cs : sharesList) {
            System.out.println(cs);
        }
        System.out.println("----------------------------------");
        System.out.println("Total Shares = " + valueOf());
    }
}

public class SAM1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StockAccountManagementInter sam =
                new StockAccountManagementImp();
        boolean check = true;
        while (check) {
            System.out.println("===== STOCK ACCOUNT MANAGEMENT =====");
            System.out.println("1. Buy Shares");
            System.out.println("2. Sell Shares");
            System.out.println("3. Print Report");
            System.out.println("4. Total Shares");
            System.out.println("5. Save");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Stock Symbol : ");
                    String buySymbol = sc.next();
                    System.out.print("Enter Number Of Shares : ");
                    int buyShares = sc.nextInt();
                    sam.buy(buyShares, buySymbol);
                    break;
                case 2:
                    System.out.print("Enter Stock Symbol : ");
                    String sellSymbol = sc.next();
                    System.out.print("Enter Number Of Shares : ");
                    int sellShares = sc.nextInt();
                    sam.sell(sellShares, sellSymbol);
                    break;
                case 3:
                    sam.printReport();
                    break;
                case 4:
                    System.out.println("Total Shares = " + sam.valueOf());
                    break;
                case 5:
                    System.out.print("Enter File Name : ");
                    String fileName = sc.next();
                    sam.save(fileName);
                    break;
                case 6:
                    check = false;
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
        System.out.println("Thank You");
        sc.close();
    }
}