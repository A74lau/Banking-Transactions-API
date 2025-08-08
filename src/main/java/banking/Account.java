package banking;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.time.LocalDateTime;

public class Account {
    private String id;
    private String ownerName;
    private double balance;
    private List<Transaction> transactions = new ArrayList<>();

    //creates a new account with the accountid, owner name and initial balance
    public Account(String ownerName, double balance) {
        this.id = UUID.randomUUID().toString();
        this.ownerName = ownerName;
        this.balance = balance;
    }

    //getter methods
    public String getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    //gets the list of transactions
    public List<Transaction> getTransactions() { return transactions; }
    
    //add a new transaction to the account's transaction history
    public void addTransaction(Transaction trans) { transactions.add(trans); }
    
    //update account balance
    public void setBalance(double balance) { this.balance = balance; }
}