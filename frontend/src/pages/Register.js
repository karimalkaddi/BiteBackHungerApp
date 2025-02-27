// src/pages/Register.js
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import apiService from "../services/apiService";

function Register() {
  const [userData, setUserData] = useState({
    businessName: "",
    businessAddress: "",
    email: "",
    mobileNumber: "",
    businessType: "Retail",
    password: "",
  });

  const [error, setError] = useState(null);
  const navigate = useNavigate();

  const handleChange = (e) => {
    setUserData({ ...userData, [e.target.name]: e.target.value });
  };

  const handleRegister = async (e) => {
    e.preventDefault();
    setError(null);

    try {
      await apiService.register(userData);
      // After a successful call to apiService.register(userData)
      alert("Registration successful! Please check your email for your OTP.");
      navigate("/verify-otp");
    } catch (err) {
      setError(
        err.response?.data?.error || "Registration failed. Please try again."
      );
    }
  };

  return (
    <div className="auth-container">
      <h2>Register</h2>
      <form onSubmit={handleRegister}>
        <input
          type="text"
          name="businessName"
          placeholder="Business Name"
          value={userData.businessName}
          onChange={handleChange}
          required
        />
        <input
          type="text"
          name="businessAddress"
          placeholder="Business Address"
          value={userData.businessAddress}
          onChange={handleChange}
          required
        />
        <input
          type="email"
          name="email"
          placeholder="Email"
          value={userData.email}
          onChange={handleChange}
          required
        />
        <input
          type="tel"
          name="mobileNumber"
          placeholder="Mobile Number"
          value={userData.mobileNumber}
          onChange={handleChange}
          required
        />
        <select
          name="businessType"
          value={userData.businessType}
          onChange={handleChange}
        >
          <option value="Retail">Retail</option>
          <option value="Technology">Technology</option>
          <option value="Finance">Finance</option>
          <option value="Healthcare">Healthcare</option>
        </select>
        <input
          type="password"
          name="password"
          placeholder="Password"
          value={userData.password}
          onChange={handleChange}
          required
        />
        <button type="submit">Register</button>
      </form>
      {error && <p className="error">{error}</p>}
    </div>
  );
}

export default Register;
