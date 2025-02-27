package com.example.backend.controller;

import com.example.backend.service.EmailService;
import com.example.business.model.Business;
import com.example.business.repository.BusinessRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Optional;
import java.util.Random;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class RegisterController {

    private final BusinessRepository repository;
    private final EmailService emailService;
    private final Random random = new Random();

    public RegisterController(BusinessRepository repository, EmailService emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Business owner) {
        Optional<Business> existingUser = repository.findByEmail(owner.getEmail());
        if (existingUser.isPresent()) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", "Email already exists"));
        }

        // Generate OTP
        String otp = String.format("%06d", random.nextInt(999999));
        owner.setOtp(otp);
        owner.setVerified(false);
        repository.save(owner);

        // Send OTP email
        emailService.sendOtpEmail(owner.getEmail(), otp);

        return ResponseEntity.status(201)
                .body(Collections.singletonMap("message", "User registered successfully. Check your email for OTP."));
    }
}
