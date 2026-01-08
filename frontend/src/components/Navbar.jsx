import { Link, useNavigate } from "react-router-dom";
import "./Navbar.css";

export default function Navbar() {
  const navigate = useNavigate();
  const user = localStorage.getItem("username");

  return (
    <div className="navbar">
      <h1><Link to="/">🎬 MovieReviews</Link></h1>

      <div className="navbar-right">
        {user ? (
          <>
            <span>{user}</span>
            <button onClick={() => { localStorage.clear(); navigate("/login"); }}>
              Logout
            </button>
          </>
        ) : (
          <>
            <Link to="/login">Login</Link>{" | "}
            <Link to="/signup">Signup</Link>
          </>
        )}
      </div>
    </div>
  );
}
