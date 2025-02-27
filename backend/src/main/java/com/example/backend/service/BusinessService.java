package com.example.backend.service;

import com.example.business.model.Business;
import com.example.business.repository.BusinessRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Optional;

@Service
public class BusinessService {
    @Autowired
    private BusinessRepository repository;

    public ResponseEntity<?> getBusinessProfile(String email) {
        System.out.println("Fetching business profile for email: " + email);

        Optional<Business> optionalBusiness = repository.findByEmail(email);
        if (!optionalBusiness.isPresent()) {
            System.out.println("User not found for email: " + email);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        System.out.println("Business profile found: " + optionalBusiness.get());
        return ResponseEntity.ok(optionalBusiness.get()); // ✅ Fixed missing semicolon
    }

    public List<Business> getAllBusinesses() {
        return repository.findAll();
    }

    public Optional<Business> getBusinessById(Long id) {
        return repository.findById(id);
    }

    public Business registerBusiness(Business business) {
        return repository.save(business);
    }

    public void deleteBusiness(Long id) {
        repository.deleteById(id);
    }
} 
