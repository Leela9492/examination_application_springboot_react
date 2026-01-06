import { useState } from "react";
import api from "../api/axios";
import "../css/Register.css";
import { Link, useNavigate } from "react-router-dom";

function Register() {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");
    const [email, setEmail] = useState("");
    const [phone, setPhone] = useState("");
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();

        // 🔴 Password match validation
        if (password !== confirmPassword) {
            alert("Password mismatch! Re-enter correctly.");
            return;
        }

        try {
            const response = await api.post("/auth/register", {
                username,
                password,
                email,
                phone,
            });

            localStorage.setItem("token", response.data.token);
            alert("User registered successfully!");
            navigate("/exam-dashboard");
        } catch (err) {
            alert("User already exists or invalid details");
        }
    };

    return (
        <div className="register-container">
            <form className="register-card" onSubmit={handleSubmit}>
                <h2>Register</h2>

                <div className="input-group">
                    <input
                        type="text"
                        placeholder="Username"
                        value={username}
                        required
                        onChange={(e) => setUsername(e.target.value)}
                    />
                </div>

                <div className="input-group">
                    <input
                        type="email"
                        placeholder="Email"
                        value={email}
                        required
                        onChange={(e) => setEmail(e.target.value)}
                    />
                </div>

                <div className="input-group">
                    <input
                        type="text"
                        placeholder="Phone Number"
                        value={phone}
                        required
                        onChange={(e) => setPhone(e.target.value)}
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

                <div className="input-group">
                    <input
                        type="password"
                        placeholder="Re-enter Password"
                        value={confirmPassword}
                        required
                        onChange={(e) => setConfirmPassword(e.target.value)}
                    />
                </div>

                <button className="register-btn" type="submit">
                    Register
                </button>

                <p className="login-text">
                    Already have an account? <Link to="/login">Login</Link>
                </p>
            </form>
        </div>
    );
}

export default Register;
