package hexlet.code.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String greeting() {
        return "Welcome to Spring!";
    }
    @GetMapping("/sentry-test")
    public void triggerError() {
        throw new RuntimeException("Test error for Bugsink");
    }
}
