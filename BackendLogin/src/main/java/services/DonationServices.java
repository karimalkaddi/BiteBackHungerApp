
package services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Tables.Donation;
import Tables.Donationspoints;
import exceptions.ResourceNotFoundException;
import repository.DonationRepo;
import repository.DonationRepository;
import repository.Donationspointsrespo;

@Service
public class DonationServices {

	@Autowired
   private DonationRepo donationRepo;

   @Autowired
	private Donationspointsrespo pointsRepo;
	
	public DonationServices() {
		super();
	}
	
	public List<Donation> getDonations() {
		return (List<Donation>) donationRepo.findAll();
	}


	public void addUser(Donation newDonation) {
		donationRepo.save(newDonation);

		  if (newDonation.getRestaurantID() != null) {
        Donationspoints dp = new Donationspoints(
            newDonation.getRestaurantID(),
            (long) newDonation.getDonationID(),
            newDonation.getName(), 
            100
        );
        pointsRepo.save(dp);
    }
}
	
	
	public Optional<Donation> findByDonationId(int donationId) {
		 return donationRepo.findByDonationId(donationId);
	}
	
	public Optional<Donation> findById(Long id) {
		return donationRepo.findById(id);
   }
   
	public Optional<Donation> findByRestaurantId(Long restaurantId) {
		 return donationRepo.findByRestaurantId(restaurantId);
	}
	
	public Optional<Donation> findByUserId(Long userId) {
		 return donationRepo.findByUserId(userId);
	}
	
	public void deleteDonationByDonationId(int donationId) {
		Donation donation = donationRepo.findByDonationId(donationId)
				  .orElseThrow(() -> new ResourceNotFoundException("Donation", "id", donationId));
		donationRepo.delete(donation);
	}

	public Donation save(Donation updatedDonation) {
		return donationRepo.save(updatedDonation);

	}

	


}



