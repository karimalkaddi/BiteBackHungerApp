package com.example.backend.controller;

import com.example.business.model.Business;
import com.example.business.repository.BusinessRepository;
import com.example.backend.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api") // Ensure all endpoints start with /api
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    private final BusinessRepository repository;

    public LoginController(BusinessRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/login")
public ResponseEntity<?> loginUser(@RequestBody Map<String, String> payload) {
    String email = payload.get("email");
    String password = payload.get("password");

    System.out.println("Received login request for email: " + email + " and password: " + password);

    Optional<Business> optionalUser = repository.findByEmail(email);
    if (!optionalUser.isPresent()) {
        System.out.println("User not found for email: " + email);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("error", "User not found"));
    }

    Business user = optionalUser.get();
    System.out.println("Stored password in DB: " + user.getPassword());

    if (!user.getPassword().equals(password)) {
        System.out.println("Password mismatch! Entered: " + password + ", Expected: " + user.getPassword());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Collections.singletonMap("error", "Invalid credentials"));
    }

    System.out.println("Login successful for email: " + email);
    return ResponseEntity.ok(new LoginResponse(user.getEmail(), user.getBusinessName(), user.getBusinessAddress(), user.getMobileNumber(), user.getBusinessType()));
}

}
