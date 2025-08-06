package ExpenseTracker.Repo;

import ExpenseTracker.Entities.Transaction;
import ExpenseTracker.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {
    Optional<User> findByFullName(String fullName);
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

}
