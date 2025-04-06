import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import DonatePage from "./Donation/Donation"; // ✅ Confirmed path
import AboutUs from "./AboutUs/AboutUs";
import Donation1 from "./Donation/Donation1";
import Donation2 from "./Donation/Donation2";
import DonationList from "./Donation/DonationList";
import CampaignList from "./Donation/CampaignList";
import Navbar from "./components/Navbar";

// ✅ Confirmed path
// ✅ NEW — must match file location

function App() {
  return (
    <BrowserRouter>
      <div className="app">
        <Navbar />
        <main className="main-content" style={{ width: "100vw" }}>
          <Routes>
            <Route path="/" element={<Navigate to="/donation" />} />
            <Route path="/about" element={<AboutUs />} />
            <Route path="/campaigns" element={<CampaignList />} />
            <Route path="/donation" element={<DonatePage />} />
            <Route path="/donation1" element={<Donation1 />} />
            <Route path="/donation2" element={<Donation2 />} />
            <Route path="/donations" element={<DonationList />} />
            <Route path="/aboutus" element={<AboutUs />} />
            <Route path="*" element={<h2>404 - Page Not Found</h2>} />
          </Routes>
        </main>
      </div>
    </BrowserRouter>
  );
}

export default App;
