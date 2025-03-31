package com.bitebackhunger.donation_platform.repository;

import com.bitebackhunger.donation_platform.model.Donation;
import com.bitebackhunger.donation_platform.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {

}
