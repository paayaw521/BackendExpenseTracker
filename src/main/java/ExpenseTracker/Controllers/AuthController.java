package ExpenseTracker.Controllers;

import ExpenseTracker.Entities.User;
import ExpenseTracker.Repo.TransactionRepo;
import ExpenseTracker.Repo.UserRepo;
import ExpenseTracker.UserNotFound;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;


    @PostMapping("/signup")
    public ResponseEntity<Object> registerUser(@RequestBody User user){
        if (userRepo.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().body("User already exists with email: " + user.getEmail());
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepo.save(user);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<Object> loginUser(@RequestBody User user) {
        User existingUser = userRepo.findByEmail(user.getEmail())
                .orElseThrow(() -> new UserNotFound("User not found with email: " + user.getEmail()));

        if (!passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid credentials");
        }

        return ResponseEntity.ok(existingUser);

    }


}
