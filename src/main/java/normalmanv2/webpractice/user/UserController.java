package normalmanv2.webpractice.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepo userRepo;

    public UserController(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        if (this.userRepo.findByUsernameAndPassword(user.getUsername(), user.getPassword()) != null) {
            return ResponseEntity.status(401).build();
        }

        User saved = this.userRepo.save(user);
        this.userRepo.flush();
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequest request) {
        User user = this.userRepo.findByUsernameAndPassword(request.username(), request.password());
        if (user == null) {
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public List<User> allUsers() {
        return this.userRepo.findAll();
    }

    public record LoginRequest(String username, String password) {}
}