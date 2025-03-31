package com.bitebackhunger.donation_platform.repository;

import com.bitebackhunger.donation_platform.model.Donation;
import com.bitebackhunger.donation_platform.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    boolean existsByDonationId(Long donationId);
    List<Payment> findByDonationId(Long donationId);
}
