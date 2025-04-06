import { useNavigate } from "react-router-dom";
import "./UserAuth.css";

const UserAuth = () => {
  const navigate = useNavigate();

  return (
    <div className="auth-container">
      <h2>User Authentication</h2>
      <div className="button-container">
        <button className="user-button" onClick={() => navigate("/user-login")}>
          Login
        </button>
        <button
          className="user-button"
          onClick={() => navigate("/user-register")}
        >
          Register
        </button>
      </div>
    </div>
  );
};

export default UserAuth;
