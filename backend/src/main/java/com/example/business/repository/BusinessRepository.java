package com.example.business.repository;

import com.example.business.model.Business;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BusinessRepository extends JpaRepository<Business, Long> {
   
        Optional<Business> findByEmail(String email); // Add this method to check for duplicate emails
    
}