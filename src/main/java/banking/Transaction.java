package banking;

import java.util.UUID;
import java.time.LocalDateTime;

public class Transaction {
    private String id;
    private String fromAccountId;
    private String toAccountId;
    private double amount;
    private LocalDateTime timestamp;

    //creates a new transaction with a unique id, the accountid of the sender/receiver, the amount and the timestamp
    public Transaction(String fromAccountId, String toAccountId, double amount) {
        this.id = UUID.randomUUID().toString();
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    //getter methods
    public String getId() { return id; }
    public String getFromAccountId() { return fromAccountId; }
    public String getToAccountId() { return toAccountId; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
}