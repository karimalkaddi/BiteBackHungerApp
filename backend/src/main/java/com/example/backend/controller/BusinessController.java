package com.example.backend.controller;

import com.example.business.model.Business;
import com.example.business.repository.BusinessRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class BusinessController {

    private final BusinessRepository repository;

    public BusinessController(BusinessRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/profile/{email}")
    public ResponseEntity<?> getBusinessProfile(@PathVariable String email) {
        System.out.println("Fetching business profile for email: " + email);
        Optional<Business> optionalBusiness = repository.findByEmail(email);
        if (!optionalBusiness.isPresent()) {
            System.out.println("User not found for email: " + email);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("{\"error\": \"User not found\"}");
        }
        System.out.println("Business profile found: " + optionalBusiness.get());
        return ResponseEntity.ok(optionalBusiness.get());
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getAllProfiles() {
        System.out.println("Fetching all business profiles");
        return ResponseEntity.ok(repository.findAll());
    }
    @PutMapping("/profile/update")
    public ResponseEntity<?> updateBusinessProfile(@RequestBody Business updatedBusiness) {
        // Use email as the unique identifier – this field will NOT be updated.
        Optional<Business> optionalBusiness = repository.findByEmail(updatedBusiness.getEmail());
        if (!optionalBusiness.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body(Collections.singletonMap("error", "User not found"));
        }
        Business existingBusiness = optionalBusiness.get();
        // Update fields except email
        existingBusiness.setBusinessName(updatedBusiness.getBusinessName());
        existingBusiness.setBusinessAddress(updatedBusiness.getBusinessAddress());
        existingBusiness.setMobileNumber(updatedBusiness.getMobileNumber());
        existingBusiness.setBusinessType(updatedBusiness.getBusinessType());
        
        repository.save(existingBusiness);
        return ResponseEntity.ok(existingBusiness);
    }
}
