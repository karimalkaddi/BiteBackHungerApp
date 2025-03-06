
import { Routes, Route, Link } from "react-router-dom"; // ✅ Import React Router components
import AboutUs from "./AboutUs"; // ✅ Import AboutUs component
import DonatePage from "./Donation"; // ✅ Import DonatePage component

function App() {
  

  return (
    <div>
      {/* ✅ Navigation Menu */}
      <nav style={{ textAlign: "center", padding: "10px", backgroundColor: "#2e7d32", color: "white" }}>
        <Link to="/" style={{ margin: "10px", color: "white", textDecoration: "none", fontSize: "18px" }}>About Us</Link>
        <Link to="/donate" style={{ margin: "10px", color: "white", textDecoration: "none", fontSize: "18px" }}>Donate</Link>
      </nav>

      {/* ✅ Define Routes */}
      <Routes>
        <Route path="/" element={<AboutUs />} />
        <Route path="/donate" element={<DonatePage />} />
      </Routes>
    </div>
  );
}

export default App;

