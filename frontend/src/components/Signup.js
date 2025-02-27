import React, { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";
import { useNavigate } from "react-router-dom";

const Signup = () => {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [otp, setOtp] = useState("");
  const [showOtpInput, setShowOtpInput] = useState(false);
  const navigate = useNavigate();

  const handleSignup = async () => {
    try {
      const response = await axios.post("http://localhost:8080/api/register", {
        email,
        password,
      });

      const message = response.data.message || "Signup successful!";
      toast.success(message);
      setShowOtpInput(true);
    } catch (error) {
      const errorMessage = error.response?.data?.error || "Signup failed!";
      toast.error(errorMessage);
    }
  };

  const handleVerifyOtp = async () => {
    try {
      const response = await axios.post(
        "http://localhost:8080/api/verify-otp",
        {
          email,
          otp,
        }
      );

      const message = response.data.message || "OTP verified successfully!";
      toast.success(message);
      navigate("/login");
    } catch (error) {
      const errorMessage =
        error.response?.data?.error || "OTP verification failed!";
      toast.error(errorMessage);
    }
  };

  return (
    <div>
      <h2>Signup</h2>
      <input
        type="email"
        placeholder="Email"
        value={email}
        onChange={(e) => setEmail(e.target.value)}
      />
      <input
        type="password"
        placeholder="Password"
        value={password}
        onChange={(e) => setPassword(e.target.value)}
      />
      <button onClick={handleSignup}>Request OTP</button>

      {showOtpInput && (
        <>
          <input
            type="text"
            placeholder="Enter OTP"
            value={otp}
            onChange={(e) => setOtp(e.target.value)}
          />
          <button onClick={handleVerifyOtp}>Verify OTP</button>
        </>
      )}
    </div>
  );
};

export default Signup;
