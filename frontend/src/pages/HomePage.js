import React from "react";
import { Link } from "react-router-dom";

function HomePage() {
  return (
    <div className="homepage-container">
      <h1>Welcome to Our Platform</h1>
      <p>Please choose an option:</p>
      <div className="homepage-buttons">
        <Link to="/login">
          <button>Login</button>
        </Link>
        <Link to="/register">
          <button>Register</button>
        </Link>
      </div>
    </div>
  );
}

export default HomePage;
