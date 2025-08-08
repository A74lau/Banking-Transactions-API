package banking;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BankService {
    //used to store accounts based on id
    private Map<String, Account> accounts = new HashMap<>();

    //create and store a new account
    public Account createAccount(String ownerName, double balance) {
        Account account = new Account(ownerName, balance);
        accounts.put(account.getId(), account);
        return account;
    }

    //transfer money from one account to another
    public Transaction transfer(String fromAccountId, String toAccountId, double amount) {
        //get source and destination accounts
        Account fromAccount = Optional.ofNullable(accounts.get(fromAccountId))
            .orElseThrow(() -> new IllegalArgumentException("Source account not found"));
        
        Account toAccount = Optional.ofNullable(accounts.get(toAccountId))
            .orElseThrow(() -> new IllegalArgumentException("Destination account not found"));

        //validate balance and minimum amount
        if (fromAccount.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient funds");
        }

        if (amount < 1.0) {
            throw new IllegalArgumentException("Minimum transfer amount is 1.00");
        }

        //update balances
        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        //record the transaction in both accounts
        Transaction transaction = new Transaction(fromAccountId, toAccountId, amount);
        fromAccount.addTransaction(transaction);
        toAccount.addTransaction(transaction);

        return transaction;
    }

    //get all transactions for an account
    public List<Transaction> getTransactions(String accountId) {
        Account account = getAccount(accountId);
        return account.getTransactions();
    }

    //get an account by id or throw if missing
    public Account getAccount(String accountId) {
        Account account = accounts.get(accountId);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        return account;
    }
}