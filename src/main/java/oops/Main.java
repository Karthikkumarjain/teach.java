package oops;//package oops;
//
//import java.math.BigDecimal;
//
//public class Main {
//    public static void main(String[] args) {
//        Wallet w = new Wallet("Karthik", new BigDecimal("500.00"));
//        w.deposit(new BigDecimal("200.50"));
//        System.out.println("Balance: " + w.getBalance()); // 700.50
//    }
//}

import java.math.BigDecimal;
import java.util.*;

public class Main {
    enum TransactionType { INCOME, EXPENSE }

    record Transaction(String category, BigDecimal amount, TransactionType type) {}

    static Map<String,BigDecimal> totalExpenseByCategory(List<Transaction> transactions){
        if(transactions==null||transactions.isEmpty()){
            Collections.emptyMap();
        }

        Map<String, BigDecimal> Map = null;
        return Map;
    }

    public static void main(String[] args) {
        Map<String, BigDecimal> totals = new HashMap<>();

        // If "Food" isn't in the map, inserts 120.00. If it IS, runs BigDecimal::add!
        totals.merge("Food", new BigDecimal("120.00"), BigDecimal::add);
        totals.merge("Food", new BigDecimal("80.50"), BigDecimal::add);

        System.out.println(totals); // {Food=200.50}
    }
}