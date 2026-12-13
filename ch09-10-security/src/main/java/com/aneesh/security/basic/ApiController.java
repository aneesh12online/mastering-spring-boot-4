package com.aneesh.security.basic;

import java.security.Principal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/home")
    public String home() {
        return "Welcome to the home page!";
    }

    @GetMapping("/api/user/profile")
    public String user(Principal principal) {
        return "Welcome, " + principal.getName() + "!";
    }

    @GetMapping("/api/admin/dashboard")
    public String admin() {
        return "Welcome, Admin!";
    }
}
