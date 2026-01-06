import { useState } from "react";
import "../css/Login.css";
import api from "../api/axios";
import { Link, useNavigate } from "react-router-dom";


function Login() {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const response = await api.post("/auth/login", {
                username,
                password,
            });

            localStorage.setItem("token", response.data.token);
            navigate("/exam-dashboard");
        } catch (err) {
            alert("Invalid username or password");
        }
    };

    return (
        <div className="login-container">
            <form className="login-card" onSubmit={handleSubmit}>
                <h2>Login</h2>

                <div className="input-group">
                    <input
                        type="text"
                        placeholder="Email"
                        value={username}
                        required
                        onChange={(e) => setUsername(e.target.value)}
                    />
                </div>

                <div className="input-group">
                    <input
                        type="password"
                        placeholder="Password"
                        value={password}
                        required
                        onChange={(e) => setPassword(e.target.value)}
                    />
                </div>

                <button className="login-btn" type="submit">
                    Login
                </button>

                <p className="signup-text">
                    Don’t have an account? <Link to="/register">Sign up</Link>
                </p>
            </form>
        </div>
    );
}

export default Login;
