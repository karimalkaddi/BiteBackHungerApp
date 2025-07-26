package RestController;

import Tables.Donationspoints;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import repository.Donationspointsrespo;

import java.util.List;

@RestController
@RequestMapping("/api/points")
@CrossOrigin(origins = "*") // Allow frontend to access
public class DonationPointsController {

    @Autowired
    private Donationspointsrespo donationspointsrespo;

    // Get total points for a restaurant
    @GetMapping("/restaurant/{restaurantId}")
    public int getTotalPointsForRestaurant(@PathVariable Long restaurantId) {
        List<Donationspoints> pointsList = donationspointsrespo.findByRestaurantId(restaurantId);
        return pointsList.stream()
                         .mapToInt(Donationspoints::getPointsAwarded)
                         .sum();
    }
}