// src/pages/Login.js
import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import apiService from "../services/apiService";

function Login({ setUser }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState(null);
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    setError(null);
    try {
      console.log("Logging in with:", { email, password });
      const user = await apiService.login(email, password);
      console.log("User logged in:", user);
      if (!user || !user.email) {
        throw new Error("Invalid user data received from the backend");
      }
      setUser(user);
      navigate("/profile");
    } catch (err) {
      console.error("Login Error:", err.message);
      setError(err.message || "Invalid credentials! Please try again.");
    }
  };

  return (
    <div className="auth-container">
      <h2>Login</h2>
      <form onSubmit={handleLogin}>
        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />
        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />
        <button type="submit">Login</button>
      </form>
      <Link
        to="/forgot-password"
        style={{ display: "block", marginTop: "10px" }}
      >
        Forgot Password?
      </Link>
      {error && <p className="error">{error}</p>}
    </div>
  );
}

export default Login;
