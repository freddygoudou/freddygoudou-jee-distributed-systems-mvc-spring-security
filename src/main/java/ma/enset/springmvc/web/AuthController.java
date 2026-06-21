package ma.enset.springmvc.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/notAuthorized")
    public String notAuthorized() {
        return "auth/notAuthorized";
    }
}