package com.bitebackhunger.donation_platform.service;

import com.bitebackhunger.donation_platform.model.Donor;
import com.bitebackhunger.donation_platform.repository.DonorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    public Donor saveDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    public Donor getDonorById(Long id) {
        return donorRepository.findById(id).orElse(null);
    }
}
