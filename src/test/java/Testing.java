import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Testing {

    record Transaction(String category, double expense, String type) {
    }


    // YOUR CODE HERE:
    // 1. Create a HashMap<String, Double>
    // 2. Loop through transactions
    // 3. Skip if amount <= 0 OR type is not "EXPENSE"
    // 4. Add amount to the category's total
    // 5. Return the map

    public Map<String, Double> totalExpense(List<Transaction> transactions) {
        Map<String, Double> hMap = new HashMap<>();
        for (Transaction t : transactions) {
            if (t.expense() <= 0 || !"EXPENSE".equals(t.type())) {
                continue;
            }
            hMap.put(t.category(), hMap.getOrDefault(t.category(), 0.0) + t.expense());
        }
        return hMap;


    }

    public List<Transaction> totalExpenseWithStreams(List<Transaction> transactions) {
       return transactions.stream().filter(t->t.expense()>=0&&"EXPENSE".equals(t.type)).toList();


    }
    public Map<String, Double> totalExpenseWithStreamsAsMap(List<Transaction> transactions) {
        return transactions.stream().filter(t->t.expense()>=0&&"EXPENSE".equals(t.type)).collect(Collectors.groupingBy(Transaction::category,Collectors.summingDouble(Transaction::expense)));


    }

    public static void main(String[] args) {

        List<Transaction> list = List.of(
                new Transaction("Food", 120.0, "EXPENSE"),
                new Transaction("Salary", 5000.0, "INCOME"),
                new Transaction("Food", 80.0, "EXPENSE"),
                new Transaction("Travel", -20.0, "EXPENSE"),
                new Transaction("Travel", 50.0, "EXPENSE")
        );
        Testing test = new Testing();

System.out.println(test.totalExpense(list));
        System.out.println(test.totalExpenseWithStreams(list));

    }


}
