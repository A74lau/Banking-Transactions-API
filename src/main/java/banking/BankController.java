package banking;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BankController {
    private final BankService service;

    //inject the bank service through the constructor
    public BankController(BankService service) {
        this.service = service;
    }

    //create a new account
    @PostMapping("/account")
     public ResponseEntity<Account> createAccount(
            @RequestParam String ownerName,
            @RequestParam double balance) {
        
        //validation for ownerName
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name is required");
        }
        ownerName = ownerName.trim();
        if (ownerName.length() < 2 || ownerName.length() > 50) {
            throw new IllegalArgumentException("Name must be 2-50 characters");
        }
        if (!ownerName.matches("^[a-zA-Z ]+$")) {
            throw new IllegalArgumentException("Name can only contain letters and spaces");
        }
        
        //validation for balance
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        Account account = service.createAccount(ownerName, balance);
        return ResponseEntity.ok(account);
    }

    //transfer funds between two accounts
    @PostMapping("/transfers")
    public ResponseEntity<Transaction> transferFunds(
            @RequestParam String fromAccountId,
            @RequestParam String toAccountId,
            @RequestParam double amount) {
        
        //validation for account IDs
        if (fromAccountId.equals(toAccountId)) {
            throw new IllegalArgumentException("Cannot transfer money to the same account");
        }

        if (fromAccountId == null || fromAccountId.trim().isEmpty()) {
            throw new IllegalArgumentException("Source account ID is required");
        }
        if (toAccountId == null || toAccountId.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination account ID is required");
        }
        
        //validation for amount
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Transaction transaction = service.transfer(
            fromAccountId.trim(), 
            toAccountId.trim(), 
            amount
        );
        return ResponseEntity.ok(transaction);
    }

    //get all transactions for an account
    @GetMapping("/account/{id}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String id) {
        return ResponseEntity.ok(service.getTransactions(id));
    }

    //get account details by id
    @GetMapping("/account/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable String id) {
        return ResponseEntity.ok(service.getAccount(id));
    }
}