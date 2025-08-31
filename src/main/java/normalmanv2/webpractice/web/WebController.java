package normalmanv2.webpractice.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    @GetMapping("/create")
    public String create() {
        return "create-user";
    }

    @GetMapping("/login")
    public String login() {
        return "login-user";
    }
}
