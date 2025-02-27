package com.example.backend.controller;

import com.example.business.model.Business;
import com.example.business.repository.BusinessRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class OTPVerificationController {

    private final BusinessRepository repository;

    public OTPVerificationController(BusinessRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Map<String, String>> verifyOtp(@RequestBody Map<String, String> payload) {
        Map<String, String> response = new HashMap<>();
        String email = payload.get("email");
        String otp = payload.get("otp");
    
        if (email == null || otp == null || email.isEmpty() || otp.isEmpty()) {
            response.put("error", "Email and OTP are required.");
            return ResponseEntity.badRequest().body(response);
        }
    
        Optional<Business> optionalBusiness = repository.findByEmail(email);
        if (!optionalBusiness.isPresent()) {
            response.put("error", "Invalid email.");
            return ResponseEntity.badRequest().body(response);
        }
    
        Business business = optionalBusiness.get();
        if (otp.equals(business.getOtp())) {
            business.setVerified(true);
            business.setOtp(null);
            repository.save(business);
    
            response.put("message", "OTP verified successfully!");
            return ResponseEntity.ok(response);
        } else {
            response.put("error", "Invalid OTP.");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    
}
