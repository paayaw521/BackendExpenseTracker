package ExpenseTracker.Repo;

import ExpenseTracker.Entities.Transaction;
import ExpenseTracker.TransactionNotFound;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction,Long> {
    List<Transaction> findByName(String name);
    List<Transaction> findByAmount(double amount);
    List<Transaction> findByCategory(String category);
    List<Transaction> findByDate(LocalDateTime date);

    List<Transaction> findByNameAndCategory(String name, String category);
    List<Transaction> findByNameAndAmount(String name, double amount);
    List<Transaction> findByNameAndDate(String name, LocalDateTime date);
    double findTotal();
    List<Transaction> findByUserId(Long userId);

}
