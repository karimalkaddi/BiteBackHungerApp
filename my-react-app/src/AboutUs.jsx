import { useEffect, useState } from "react";

const AboutUs = () => {
  const [missionText, setMissionText] = useState("");

  useEffect(() => {
    setMissionText(
      "Bite Back Hunger is dedicated to tackling food insecurity in London by connecting local food banks, charities, and businesses to ensure that those in need have access to nutritious meals. Our mission aligns with the UN Sustainable Development Goal of Zero Hunger."
    );
  }, []);

  return (
    <div
      style={{
        minHeight: "100vh",
        backgroundImage: "url('https://source.unsplash.com/1600x900/?food,poverty')",
        backgroundSize: "cover",
        backgroundPosition: "center",
        display: "flex",
        flexDirection: "column",
        alignItems: "center",
      }}
    >
      <header style={{ width: "100%", textAlign: "center", padding: "20px", background: "#ff5733", color: "white" }}>
        <h1 style={{ fontSize: "24px", fontWeight: "bold" }}>About Bite Back Hunger</h1>
      </header>
      
      <div style={{ width: "80%", background: "rgba(144, 238, 144, 0.9)", padding: "20px", marginTop: "20px", borderRadius: "10px" }}>
        <section style={{ background: "white", padding: "20px", borderRadius: "8px", marginBottom: "20px" }}>
          <h2 style={{ fontSize: "20px", fontWeight: "bold" }}>Our Mission</h2>
          <p style={{ color: "black", fontSize: "16px" }}>{missionText}</p>
        </section>

        <section style={{ background: "white", padding: "20px", borderRadius: "8px", marginBottom: "20px" }}>
          <h2 style={{ fontSize: "20px", fontWeight: "bold" }}>How We Help</h2>
          <p style={{ color: "black", fontSize: "16px" }}>
            We provide a web application that allows users to locate nearby food banks, donate food and funds, and coordinate food deliveries from local restaurants to food charities. Our platform also supports shelters by offering access to resources for those in need of a safe place to stay.
          </p>
        </section>

        <section style={{ background: "white", padding: "20px", borderRadius: "8px" }}>
          <h2 style={{ fontSize: "20px", fontWeight: "bold" }}>Security & Community</h2>
          <p style={{ color: "black", fontSize: "16px" }}>
            Security is a top priority. We implement two-factor authentication and encrypted transactions to protect our users. Our community-focused platform welcomes volunteers who wish to contribute time, resources, and skills to support our cause.
          </p>
        </section>
      </div>
      
      <footer style={{ width: "100%", textAlign: "center", padding: "20px", background: "#222", color: "white", marginTop: "20px" }}>
        <p>&copy; 2025 Bite Back Hunger. All Rights Reserved.</p>
      </footer>
    </div>
  );
};

export default AboutUs;
