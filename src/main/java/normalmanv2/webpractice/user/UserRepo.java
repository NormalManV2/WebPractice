package normalmanv2.webpractice.user;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
    User findByUsernameAndPassword(String username, String password);
}
