package com.bitebackhunger.donation_platform.service;

import com.bitebackhunger.donation_platform.model.Campaign;
import com.bitebackhunger.donation_platform.model.Donation;
import com.bitebackhunger.donation_platform.model.Donor;
import com.bitebackhunger.donation_platform.repository.CampaignRepository;
import com.bitebackhunger.donation_platform.repository.DonationRepository;
import com.bitebackhunger.donation_platform.repository.DonorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class DonationService {

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private CampaignRepository campaignRepository;

    public Donation saveDonation(Donation donation) {
        // Fetch the complete donor entity
        if (donation.getDonor() != null && donation.getDonor().getId() != null) {
            Donor donor = donorRepository.findById(donation.getDonor().getId())
                .orElseThrow(() -> new RuntimeException("Donor not found"));
            donation.setDonor(donor);
        }

        // Fetch the complete campaign entity if provided
        if (donation.getCampaign() != null && donation.getCampaign().getId() != null) {
            Campaign campaign = campaignRepository.findById(donation.getCampaign().getId())
                .orElseThrow(() -> new RuntimeException("Campaign not found"));
            donation.setCampaign(campaign);
        }

        return donationRepository.save(donation);
    }

    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }

    public Donation updateDonation(Long id, Donation updatedDonation) {
        Donation existingDonation = donationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Donation not found with id: " + id));

        // Update fields
        if (updatedDonation.getAmount() != null) {
            existingDonation.setAmount(updatedDonation.getAmount());
        }
        if (updatedDonation.getPaymentStatus() != null) {
            existingDonation.setPaymentStatus(updatedDonation.getPaymentStatus());
        }
        if (updatedDonation.getPaymentMethod() != null) {
            existingDonation.setPaymentMethod(updatedDonation.getPaymentMethod());
        }

        // Update campaign if provided
        if (updatedDonation.getCampaign() != null && updatedDonation.getCampaign().getId() != null) {
            Campaign campaign = campaignRepository.findById(updatedDonation.getCampaign().getId())
                .orElseThrow(() -> new RuntimeException("Campaign not found"));
            existingDonation.setCampaign(campaign);
        }

        // Update donor if provided
        if (updatedDonation.getDonor() != null && updatedDonation.getDonor().getId() != null) {
            Donor donor = donorRepository.findById(updatedDonation.getDonor().getId())
                .orElseThrow(() -> new RuntimeException("Donor not found"));
            existingDonation.setDonor(donor);
        }

        return donationRepository.save(existingDonation);
    }

    public Donation getDonationById(Long id) {
        return donationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Donation not found with id: " + id));
    }
}
