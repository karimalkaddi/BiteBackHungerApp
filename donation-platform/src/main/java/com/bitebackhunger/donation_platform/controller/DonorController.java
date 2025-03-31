package com.bitebackhunger.donation_platform.controller;

import com.bitebackhunger.donation_platform.model.Donor;
import com.bitebackhunger.donation_platform.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class DonorController {

    @Autowired
    private DonorService donorService;

    @PostMapping
    public ResponseEntity<?> registerDonor(@RequestBody Donor donor) {
        try {
            Donor savedDonor = donorService.saveDonor(donor);
            return ResponseEntity.ok(savedDonor);
        } catch (RuntimeException e) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDonorById(@PathVariable Long id) {
        try {
            Donor donor = donorService.getDonorById(id);
            if (donor != null) {
                return ResponseEntity.ok(donor);
            }
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Donor not found"));
        } catch (RuntimeException e) {
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", e.getMessage()));
        }
    }
}
