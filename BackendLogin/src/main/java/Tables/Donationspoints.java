package Tables;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Donationspoints {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long restaurantId;
    private Long donationId;
    private String restaurantName; 
    private int pointsAwarded;
    private LocalDateTime awardedAt;

    public Donationspoints() {}

    public Donationspoints(Long restaurantId, Long donationId, String restaurantName, int pointsAwarded) {
        this.restaurantId = restaurantId;
        this.donationId = donationId;
        this.restaurantName = restaurantName;
        this.pointsAwarded = pointsAwarded;
        this.awardedAt = LocalDateTime.now();
    }

    // ✅ Getter and Setter for restaurantName
    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public int getPointsAwarded() {
    return pointsAwarded;
}

    // Other getters/setters...
}