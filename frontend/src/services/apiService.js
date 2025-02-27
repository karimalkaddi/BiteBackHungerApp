import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api";

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: { "Content-Type": "application/json" },
});

const apiService = {
  register: async (userData) => {
    try {
      const response = await api.post("/register", userData);
      return response.data;
    } catch (error) {
      throw new Error(error.response?.data?.error || "Registration failed.");
    }
  },

  verifyOtp: async (email, otp) => {
    try {
      const response = await api.post("/verify-otp", { email, otp });
      return { message: response.data.message || "OTP Verified successfully!" };
    } catch (error) {
      throw new Error(error.response?.data || "OTP verification failed.");
    }
  },

  login: async (email, password) => {
    const cleanEmail = email.trim();
    const cleanPassword = password.trim();
    try {
      console.log("Attempting login with:", {
        email: cleanEmail,
        password: cleanPassword,
      });
      const response = await api.post("/login", {
        email: cleanEmail,
        password: cleanPassword,
      });
      console.log("Login Response:", response.data);
      if (!response.data) {
        throw new Error("No response data received from server");
      }
      localStorage.setItem("user", JSON.stringify(response.data));
      return response.data;
    } catch (error) {
      console.error("Login failed:", error.response?.data || error.message);
      throw new Error(
        error.response?.data?.error || "Invalid email or password"
      );
    }
  },

  getBusinessProfile: async (email) => {
    console.log("Fetching business profile for:", email);
    try {
      const response = await api.get(`/profile/${email}`);
      console.log("Business profile response:", response.data);
      return response.data;
    } catch (error) {
      console.error(
        "Failed to fetch business profile:",
        error.response?.data || error.message
      );
      throw new Error("Failed to fetch business profile.");
    }
  },

  updateProfile: async (profileData) => {
    try {
      const response = await api.put("/profile/update", profileData);
      console.log("Profile update response:", response.data);
      return response.data;
    } catch (error) {
      console.error(
        "Failed to update profile:",
        error.response?.data || error.message
      );
      throw new Error("Failed to update profile.");
    }
  },

  forgotPassword: async (email) => {
    try {
      // Use the new endpoint mapping: /password/forgot
      const response = await api.post("/password/forgot", { email });
      console.log("Forgot password response:", response.data);
      return response.data;
    } catch (error) {
      console.error(
        "Forgot password failed:",
        error.response?.data || error.message
      );
      throw new Error(
        error.response?.data?.error || "Failed to request password reset."
      );
    }
  },

  resetPassword: async (email, otp, newPassword) => {
    try {
      const response = await api.put("/reset-password", {
        email,
        otp,
        newPassword,
      });
      console.log("Reset password response:", response.data);
      return response.data;
    } catch (error) {
      console.error(
        "Reset password failed:",
        error.response?.data || error.message
      );
      throw new Error(
        error.response?.data?.error || "Failed to reset password."
      );
    }
  },
};

export default apiService;
