package ExpenseTracker.Services;

import ExpenseTracker.Entities.User;
import ExpenseTracker.Repo.UserRepo;
import ExpenseTracker.UserNotFound;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(User user) {
        if (userRepo.existsById(user.getId())) {
            throw new UserNotFound("User already exists with email: " + user.getEmail());
        }
        return userRepo.save(user);
    }

    public User getUserById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new UserNotFound("User not found with id: " + id));
    }

    public User getUserByFullName(String fullName) {
        return userRepo.findByFullName(fullName)
                .orElseThrow(() -> new UserNotFound("User not found with full name: " + fullName));
    }

    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new UserNotFound("User not found with email: " + email));
    }

    public User updateUser(Long id, User user) {
        if (!userRepo.existsById(id)) {
            throw new UserNotFound("User not found with id: " + id);
        }
        user.setId(id);
        return userRepo.save(user);
    }

    public void deleteUser(Long id) {
        if (!userRepo.existsById(id)) {
            throw new UserNotFound("User not found with id: " + id);
        }
        userRepo.deleteById(id);
    }

    public boolean userExists(Long id) {
        return userRepo.existsById(id);
    }

    public boolean userExistsByEmail(String email) {
        return userRepo.findByEmail(email).isPresent();
    }



}
