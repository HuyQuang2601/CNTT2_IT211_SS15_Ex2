package btvn.ex2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/api/auth/register")
    public String register() {
        return "Register endpoint";
    }

    @GetMapping("/api/auth/login")
    public String login() {
        return "Login endpoint";
    }

    @GetMapping("/api/customers")
    public String customers() {
        return "Customer data";
    }

    @GetMapping("/api/services")
    public String services() {
        return "Service data";
    }
}