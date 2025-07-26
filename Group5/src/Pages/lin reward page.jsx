import React, { useEffect, useState } from 'react';
import './lin reward.css';
import RestaurantLayout from '../Components/RestaurantLayout';

function RewardPage() {
  const [points, setPoints] = useState(0);

  // 👉 Replace this with real restaurant ID (static or from context)
  const restaurantId = 3;

  useEffect(() => {
    // Debug log
    console.log("Fetching points for restaurant:", restaurantId);

    fetch(`http://localhost:8080/api/points/restaurant/${restaurantId}`)
      .then((res) => {
        if (!res.ok) {
          throw new Error('Failed to fetch points');
        }
        return res.json(); // If the backend returns JSON like { "points": 500 }
      })
      .then((data) => {
        console.log("Received data from backend:", data);
        if (typeof data === 'number') {
          setPoints(data); // if backend returns just a number
        } else if (typeof data.points === 'number') {
          setPoints(data.points); // if backend returns { points: 500 }
        } else {
          console.error("Unexpected data:", data);
        }
      })
      .catch((err) => {
        console.error("Error fetching points:", err);
      });
  }, []);

  return (
    <div>
      <RestaurantLayout />

      <div className="container">
        <h1>Rewards Program</h1>
        <p>Earn points by donating food. Redeem your points for exclusive rewards!</p>

        <h2>Your Points: <span id="points">{points}</span></h2>

        <div className="progress-bar">
          <div className="progress" style={{ width: `${(points % 1000) / 10}%` }}>
            {Math.floor((points % 1000) / 10)}% to Next Reward
          </div>
        </div>

        <h2>Redeem Rewards</h2>
        <div className="reward-list">
          <div className="reward-item">
            <h3>$5 Gift Card</h3>
            <p>500 Points</p>
            <button className="claim-button" disabled={points < 500}>Claim</button>
          </div>
          <div className="reward-item">
            <h3>Free Meal</h3>
            <p>1000 Points</p>
            <button className="claim-button" disabled={points < 1000}>Claim</button>
          </div>
        </div>
      </div>
    </div>
  );
}

export default RewardPage;