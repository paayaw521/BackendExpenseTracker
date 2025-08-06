package ExpenseTracker.Services;

import ExpenseTracker.Entities.Transaction;
import ExpenseTracker.TransactionNotFound;
import ExpenseTracker.Repo.TransactionRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {
    private TransactionRepo transactionRepo;

    public TransactionService(TransactionRepo transactionRepo) {
        this.transactionRepo = transactionRepo;
    }

    public Transaction addTransaction(Transaction transaction) {
        return transactionRepo.save(transaction);
    }

    public Optional<Transaction> getTransactionById(long id) throws TransactionNotFound {
        return transactionRepo.findById(id);
    }

    public void deleteTransaction(long id) {
        transactionRepo.deleteById(id);
    }

    public Transaction updateTransaction(long id, Transaction transaction) throws TransactionNotFound {
        if (!transactionRepo.existsById(id)) {
            throw new TransactionNotFound("Transaction with ID " + id + " not found");
        }
        transaction.setId(id);
        return transactionRepo.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }

    public List<Transaction> getTransactionsByName(String name) {
        return transactionRepo.findByName(name);
    }

    public List<Transaction> getTransactionsByAmount(double amount) {
        return transactionRepo.findByAmount(amount);
    }

    public List<Transaction> getTransactionsByCategory(String category) {
        return transactionRepo.findByCategory(category);
    }

    public List<Transaction> getTransactionsByDate(LocalDateTime date) {
        return transactionRepo.findByDate(date);
    }

    public List<Transaction> getTransactionsByNameAndCategory(String name, String category) {
        return transactionRepo.findByNameAndCategory(name, category);
    }

    public List<Transaction> getTransactionsByNameAndAmount(String name, double amount) {
        return transactionRepo.findByNameAndAmount(name, amount);
    }

    public List<Transaction> getTransactionsByNameAndDate(String name, LocalDateTime date) {
        return transactionRepo.findByNameAndDate(name, date);
    }

    public double getTotalAmount() {
        return transactionRepo.findTotal();
    }

    public Summary getSummaryByUserId(Long userId) {
        List<Transaction> transactions = transactionRepo.findByUserId(userId);

        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction transaction : transactions) {
            if ("income".equalsIgnoreCase(transaction.getTransactionType())) {
                totalIncome += transaction.getAmount();
            } else if ("expense".equalsIgnoreCase(transaction.getTransactionType())) {
                totalExpense += transaction.getAmount();
            }
        }
        double balance = totalIncome - totalExpense;

        return new Summary(totalIncome, totalExpense, balance);
    }
}