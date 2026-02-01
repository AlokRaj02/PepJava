import java.util.*;
import java.util.stream.Collectors;

class Transaction {

    private String name;
    private int amount;

    public Transaction(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public int getAmount() {
        return amount;
    }
}

public class StreamQuestionsTransaction {

    public static void main(String[] args) {

        List<Transaction> transactions = List.of(
                new Transaction("test2", 500),
                new Transaction("test2", 500),
                new Transaction("test2", 500),
                new Transaction("test3", 5700),
                new Transaction("test1", 5600),
                new Transaction("test1", 5600),
                new Transaction("test2", 500),
                new Transaction("test3", 5700)
        );

        Map<String, Integer> result = transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getName,
                        Collectors.summingInt(Transaction::getAmount)
                ));

        System.out.println(result);
    }
}