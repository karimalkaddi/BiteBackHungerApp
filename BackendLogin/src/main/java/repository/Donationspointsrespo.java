package repository;

import Tables.Donationspoints;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface Donationspointsrespo extends JpaRepository<Donationspoints, Long> {
    List<Donationspoints> findByRestaurantId(Long restaurantId);
}
