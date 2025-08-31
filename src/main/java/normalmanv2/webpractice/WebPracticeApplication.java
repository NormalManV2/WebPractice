package normalmanv2.webpractice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SpringBootApplication
@RestController
public class WebPracticeApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebPracticeApplication.class, args);
    }

    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name) {
        return "Hello " + name;
    }

    @GetMapping("/greet")
    public String greatQuery(@RequestParam String name) {
        return "Hello " + name;
    }

    @GetMapping("/numbers")
    public List<Integer> numbers() {
        return List.of(1, 2, 3, 4, 5);
    }

    @GetMapping("/divide")
    public ResponseEntity<Integer> divide(@RequestParam int a, @RequestParam int b) {
        if (b == 0) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(a / b);
    }
}
