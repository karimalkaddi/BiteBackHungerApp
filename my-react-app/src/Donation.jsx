const DonatePage = () => {
    return (
      <div
        style={{
          minHeight: "100vh",
          backgroundImage: "url('https://source.unsplash.com/1600x900/?charity,donation')",
          backgroundSize: "cover",
          backgroundPosition: "center",
          display: "flex",
          flexDirection: "column",
          alignItems: "center",
          backgroundColor: "white"
        }}
      >
        <header style={{ width: "100%", textAlign: "center", padding: "20px", backgroundColor: "#2e7d32", color: "white" }}>
          <h1 style={{ fontSize: "24px", fontWeight: "bold" }}>Support Bite Back Hunger</h1>
        </header>
        
        <div style={{ width: "80%", backgroundColor: "white", padding: "20px", marginTop: "20px", borderRadius: "10px" }}>
          <section style={{ backgroundColor: "#a5d6a7", padding: "20px", borderRadius: "8px", marginBottom: "20px" }}>
            <h2 style={{ fontSize: "20px", fontWeight: "bold", color: "white" }}>Why Donate?</h2>
            <p style={{ color: "black", fontSize: "16px" }}>
              Your contribution helps us provide meals to families in need, support food banks, and fund community programs that combat hunger. Every donation, big or small, makes a difference.
            </p>
          </section>
  
          <section style={{ backgroundColor: "#a5d6a7", padding: "20px", borderRadius: "8px", marginBottom: "20px" }}>
            <h2 style={{ fontSize: "20px", fontWeight: "bold", color: "white" }}>How You Can Help</h2>
            <ul style={{ color: "black", fontSize: "16px" }}>
              <li>Make a one-time or recurring monetary donation.</li>
              <li>Donate food supplies to local shelters and food banks.</li>
              <li>Volunteer your time to assist in meal distribution.</li>
            </ul>
          </section>
  
          <section style={{ backgroundColor: "#a5d6a7", padding: "20px", borderRadius: "8px", marginBottom: "20px", textAlign: "center" }}>
            <h2 style={{ fontSize: "20px", fontWeight: "bold", color: "white" }}>Donate Now</h2>
            <button style={{ padding: "10px 20px", fontSize: "16px", backgroundColor: "#2e7d32", color: "white", border: "none", borderRadius: "5px", cursor: "pointer" }}>
              Donate Securely
            </button>
          </section>
        </div>
        
        <footer style={{ width: "100%", textAlign: "center", padding: "20px", backgroundColor: "#2e7d32", color: "white", marginTop: "20px" }}>
          <p>&copy; 2025 Bite Back Hunger. All Rights Reserved.</p>
        </footer>
      </div>
    );
  };
  
  export default DonatePage;