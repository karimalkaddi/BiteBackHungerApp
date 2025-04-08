import React, { useState, useEffect, useRef } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import RestaurantLayout from '../Components/RestaurantLayout';
import './DonationRSide.css';
import axios from 'axios';

function DonationRSide() {
  const location = useLocation();
  const queryParams = new URLSearchParams(location.search);
  const navigate = useNavigate();
  const donationName = queryParams.get('donationName');
  const pickUp = queryParams.get('pickUp');
  const locations = queryParams.get('location');
  const code = queryParams.get('code');
  const donationId = queryParams.get('id');
  const FCname = localStorage.getItem("F/Cname");

  const [address, setAddress] = useState(locations);
  const [error, setError] = useState(null);
  const mapRef = useRef(null);
  const pickupMapRef = useRef(null);
  const [deliveryMap, setDeliveryMap] = useState(null);
  const [pickupMap, setPickupMap] = useState(null);

  useEffect(() => {
    const check = localStorage.getItem('move');
    if (check === 'true') {
      const emailData = {
        toEmail: sessionStorage.getItem("restaurantEmail"),
        subject: "Donation completed",
        text: `Thank you for donating to ${FCname}. We hope you continue to donate and have a great day! DonationID: ${donationId}`,
      };

      axios.post('http://localhost:8080/email/send', emailData);
      alert('Donation has been delivered. Call the foodbank to verify successful dropoff.');
      navigate('/SignInHome');
      localStorage.clear();
    }
  }, [navigate, donationId, FCname]);

  // Load Google Maps script
  useEffect(() => {
    const script = document.createElement('script');
    script.src = `https://maps.googleapis.com/maps/api/js?key=AIzaSyALTuqkqvxEDo-UAiv61dQFAIPe_5qLXvk&libraries=places`;
    script.async = true;
    document.head.appendChild(script);

    script.onload = () => {
      if (locations) loadMap(locations, mapRef, setDeliveryMap);
      if (pickUp) loadMap(pickUp, pickupMapRef, setPickupMap);
    };

    return () => {
      document.head.removeChild(script);
    };
  }, [locations, pickUp]);

  const loadMap = async (address, mapElementRef, setMapState) => {
    const apiKey = 'AIzaSyALTuqkqvxEDo-UAiv61dQFAIPe_5qLXvk';
    const url = `https://maps.googleapis.com/maps/api/geocode/json?address=${encodeURIComponent(address)}&key=${apiKey}`;

    try {
      const response = await axios.get(url);
      const data = response.data;

      if (data.status === 'OK') {
        const location = data.results[0].geometry.location;
        const mapInstance = new window.google.maps.Map(mapElementRef.current, {
          center: location,
          zoom: 15,
        });

        new window.google.maps.Marker({
          position: location,
          map: mapInstance,
          title: address,
        });

        setMapState(mapInstance);
        setError(null);
      } else {
        setError('Address not found or invalid.');
      }
    } catch (err) {
      setError('Error occurred while searching for the address.');
    }
  };

  return (
    <div>
      <RestaurantLayout />

      {donationName && locations && code ? (
        <div>
          <h1>Donation Details for {donationName}</h1>
          <ul>
            <li><strong>Restaurant Name:</strong> {donationName}</li>
            <li><strong>Foodbank/Charity name:</strong> {FCname}</li>
            <li><strong>DonationID:</strong> {donationId}</li>
            <li><strong>Donation Code:</strong> {code}</li>
            <li>
              Make sure to ask for the <u><b>Donation Code</b></u> above before giving the order and confirm it matches the user <b>{FCname}</b>
            </li>
          </ul>
        </div>
      ) : (
        <p>No donation details available.</p>
      )}

      <h3>Pickup Address</h3>
      <p>{pickUp}</p>
      <div ref={pickupMapRef} style={{ height: '400px', width: '100%', marginBottom: '2rem' }} />

      <h3>Delivery Location</h3>
      <p>{locations}</p>
      <div ref={mapRef} style={{ height: '400px', width: '100%' }} />

      {error && <p style={{ color: 'red' }}>{error}</p>}
    </div>
  );
}

export default DonationRSide;
