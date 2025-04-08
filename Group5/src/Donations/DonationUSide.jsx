import React, { useState, useEffect, useRef } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import './DonationUSide.css';
import axios from 'axios';
import UserLayout from '../Components/UserLayout';
import { toast } from "react-toastify";

function DonationUSide() {
  const location = useLocation();
  const queryParams = new URLSearchParams(location.search);
  const navigate = useNavigate();

  const donationName = queryParams.get('donationName');
  const locations = queryParams.get('location');
  const pickUp = queryParams.get('pickUp');
  const code = queryParams.get('code');
  const donationId = queryParams.get('id');

  const [address, setAddress] = useState(locations);
  const [error, setError] = useState(null);
  const mapRef = useRef(null);
  const pickupMapRef = useRef(null);
  const [deliveryMap, setDeliveryMap] = useState(null);
  const [pickupMap, setPickupMap] = useState(null);

  const Uid = sessionStorage.getItem("idUser");
  const FCname = localStorage.getItem("F/Cname");

  // Submit handler
  const HandleSubmit = async () => {
    try {
      const get = await axios.get(`http://localhost:8080/Donations/findByDonationId/${donationId}`);
      const response = get.data;

      const {
        donationId: dI,
        restaurantId: RI,
        code: CO,
        location: LO,
        pickUp: PU,
        name: NA,
      } = response;

      await axios.delete(`http://localhost:8080/Donations/delete/${donationId}`);

      const dataToSend = {
        donationId: dI,
        restaurantId: RI,
        code: CO,
        location: LO,
        pickUp: PU,
        userId: Uid,
        completedTask: 'COMPLETEDTASK',
        name: NA,
      };

      await axios.post('http://localhost:8080/Donations/AddDonations', dataToSend);
      localStorage.setItem("move", "true");

      const emailData = {
        toEmail: sessionStorage.getItem("userEmail"),
        subject: "Donation completed",
        text: `Thank you for assisting the donation from ${donationName} to ${FCname}. We hope you continue to donate or assist and have a great day! DonationID: ${donationId}`,
      };

      await axios.post('http://localhost:8080/email/send', emailData);
      toast.success("✅ Donation completed");
      setTimeout(() => navigate("/SignInHome"), 1500);
    } catch (err) {
      toast.error("Something went wrong during submission");
    }
  };

  // Check if donation was already moved
  useEffect(() => {
    const check = localStorage.getItem('move');
    if (check === 'true') {
      toast.success('Donation has been delivered');
      navigate('/SignInHome');
      localStorage.clear();
    }
  }, [navigate]);

  // Load Google Maps script and initialize maps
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

  // Map loader function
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
      <UserLayout />
      {donationName && locations && code ? (
        <div>
          <h1>Donation Details from {donationName}</h1>
          <ul>
            <li><strong>Restaurant Name:</strong> {donationName}</li>
            <li><strong>Foodbank/Charity name:</strong> {FCname}</li>
            <li><strong>DonationID:</strong> {donationId}</li>
            <li><strong>Donation Code:</strong> {code}</li>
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

      <div>
        <button onClick={HandleSubmit} type="button">
          Submit
        </button>
      </div>
    </div>
  );
}

export default DonationUSide;
