package ExpenseTracker.Controllers;

import ExpenseTracker.Entities.Transaction;
import ExpenseTracker.Repo.TransactionRepo;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionRepo transactionRepo;

    public TransactionController(TransactionRepo transactionRepo) {

    this.transactionRepo = transactionRepo;}

    @PostMapping
    public void addTransaction(Transaction transaction) {
        transactionRepo.save(transaction);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable Long id) {
        transactionRepo.deleteById(id);
    }

    @GetMapping("/{id}")
    public Transaction getTransaction(@PathVariable Long id) {
        return transactionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
    }

    @PutMapping("/{id}")
    public Transaction updateTransaction(@PathVariable Long id, @RequestBody Transaction transaction) {
        if (!transactionRepo.existsById(id)) {
            throw new RuntimeException("Transaction not found with id: " + id);
        }
        transaction.setId(id);
        return transactionRepo.save(transaction);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }

    @GetMapping("/name/{name}")
    public List<Transaction> getTransactionsByName(@PathVariable String name) {
        return transactionRepo.findByName(name);
    }

    @GetMapping("/amount/{amount}")
    public List<Transaction> getTransactionsByAmount(@PathVariable double amount) {
        return transactionRepo.findByAmount(amount);
    }

    @GetMapping("/category/{category}")
    public List<Transaction> getTransactionsByCategory(@PathVariable String category) {
        return transactionRepo.findByCategory(category);
    }

    @GetMapping("/date/{date}")
    public List<Transaction> getTransactionsByDate(@PathVariable String date) {
        LocalDateTime localDateTime = LocalDateTime.parse(date);
        return transactionRepo.findByDate(localDateTime);
    }



}
