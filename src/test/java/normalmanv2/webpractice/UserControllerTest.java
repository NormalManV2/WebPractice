package normalmanv2.webpractice;

import normalmanv2.webpractice.user.User;
import normalmanv2.webpractice.user.UserRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {

    @Autowired
    private UserRepo userRepo;

    @BeforeEach
    void cleanDatabase() {
        this.userRepo.deleteAll();
    }

    @Test
    void testUserCreation() {
        User user = new User("alice", "123", 25);
        User saved = this.userRepo.save(user);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getUsername()).isEqualTo("alice");
        assertThat(saved.getPassword()).isEqualTo("123");
        assertThat(saved.getAge()).isEqualTo(25);
    }

    @Test
    void testFindByUsernameAndPassword() {
        User user = new User("bob", "pass", 30);
        this.userRepo.save(user);

        User fetched = this.userRepo.findByUsernameAndPassword("bob", "pass");
        assertThat(fetched).isNotNull();
        assertThat(fetched.getUsername()).isEqualTo("bob");
        assertThat(fetched.getPassword()).isEqualTo("pass");
    }

    @Test
    void testLoginFailsForWrongPassword() {
        User user = new User("carol", "mypassword", 20);
        this.userRepo.save(user);

        User fetched = userRepo.findByUsernameAndPassword("carol", "wrongpass");
        assertThat(fetched).isNull();
    }

    @Test
    void testDatabasePersistenceWithinSession() {
        User user = new User("dave", "secret", 40);
        this.userRepo.save(user);

        assertThat(this.userRepo.findAll()).hasSize(1);
        this.userRepo.deleteAll();
        assertThat(this.userRepo.findAll()).isEmpty();
    }

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testUserCreationViaHttp() throws Exception {
        mockMvc.perform(post("/api/users/create")
                        .param("username", "eve")
                        .param("password", "123")
                        .param("age", "22"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("eve"));
    }

}
