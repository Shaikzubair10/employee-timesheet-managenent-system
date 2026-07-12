import { useState } from "react";
import { loginUser } from "../services/authService";
import { Link, useNavigate } from "react-router-dom";
import AuthCard from "../components/AuthCard";

function LoginPage() {

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");

    const navigate = useNavigate();

    const handleLogin = async () => {

        try {

            const response = await loginUser(
                email,
                password
            );

            localStorage.setItem(
                "token",
                response.token
            );

            localStorage.setItem(
                "role",
                response.role
            );

            localStorage.setItem(
                "employeeId",
                response.employeeId
            );

            localStorage.setItem(
                "employeeName",
                response.employeeName
            );

            // alert("Login Successful");

            if (response.role === "ADMIN") {

                navigate("/admin-dashboard");

            } else if (response.role === "MANAGER") {

                navigate("/manager-dashboard");

            } else if (response.role === "TEAM_LEADER") {

                navigate("/teamleader-dashboard");

            } else if (response.role === "EMPLOYEE") {

                navigate("/employee-dashboard");

            } else {

                alert("Unknown Role");
            }

        } catch (error) {

            console.error(error);

            if (error.response?.status === 401) {

                alert("Invalid Credentials");

            } else {

                alert("Login Failed");
            }
        }
    };

    return (

        <AuthCard>

            <h1>
                Employee Timesheet Login
            </h1>

            <input
                className="login-input"
                type="email"
                placeholder="Enter Email"
                value={email}
                onChange={(e) =>
                    setEmail(e.target.value)
                }
            />

            <br />
            <br />

            <input
                className="login-input"
                type="password"
                placeholder="Enter Password"
                value={password}
                onChange={(e) =>
                    setPassword(e.target.value)
                }
            />

            <br />
            <br />

            <button
                className="login-button"
                onClick={handleLogin}
            >
                Login
            </button>

            <br />
            <br />

            <Link to="/forgot-password">
                Forgot Password?
            </Link>

            <br />
            <br />

            <Link to="/signup">
                Create New Account
            </Link>

        </AuthCard>
    );
}

export default LoginPage;