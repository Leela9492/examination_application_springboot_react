import { Link } from "react-router-dom";
import "../css/Home.css";

function Home() {
  return (
    <div className="home">
      {/* Navbar */}
      <nav className="navbar">
        <div className="logo">Exam Portal</div>

        <div className="nav-buttons">
          <Link to="/login" className="btn btn-outline">
            Login
          </Link>
          <Link to="/register" className="btn btn-filled">
            Sign Up
          </Link>
        </div>
      </nav>

      {/* Hero */}
      <div className="hero">
        <div className="hero-content">
          <h1>ONLINE</h1>
          <h2>EXAM PORTAL</h2>
          <p>Secure • Scalable • Smart Examination System</p>
        </div>
      </div>
    </div>
  );
}

export default Home;
