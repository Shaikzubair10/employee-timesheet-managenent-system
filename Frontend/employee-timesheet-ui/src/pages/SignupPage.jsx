import { useState } from "react";
import AuthCard from "../components/AuthCard";
import { signupUser } from "../services/signupService";

function SignupPage() {

    const [fullName, setFullName] = useState("");
    const [email, setEmail] = useState("");
    const [phoneNumber, setPhoneNumber] = useState("");
    const [designation, setDesignation] = useState("");
    const [password, setPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");
    const [roleId, setRoleId] = useState("");
    const [departmentId, setDepartmentId] = useState("");

    const handleSignup = async () => {

        try {

            if (password !== confirmPassword) {

                alert("Passwords do not match");

                return;
            }

            const signupData = {

                employeeName: fullName,
                email: email,
                password: password,
                phoneNumber: phoneNumber,
                designation: designation,
                roleId: Number(roleId),
                departmentId: Number(departmentId)
            };

            const response = await signupUser(
                signupData
            );

            alert(response);

        } catch (error) {

            console.log(error);

            alert("Signup Failed");
        }
    };

    return (

        <AuthCard>

            <h1>
                Create Account
            </h1>

            <input
                className="login-input"
                type="text"
                placeholder="Full Name"
                value={fullName}
                onChange={(e) =>
                    setFullName(e.target.value)
                }
            />

            <br />
            <br />

            <input
                className="login-input"
                type="email"
                placeholder="Email Address"
                value={email}
                onChange={(e) =>
                    setEmail(e.target.value)
                }
            />

            <br />
            <br />

            <input
                className="login-input"
                type="text"
                placeholder="Phone Number"
                value={phoneNumber}
                onChange={(e) =>
                    setPhoneNumber(e.target.value)
                }
            />

            <br />
            <br />

            <input
                className="login-input"
                type="text"
                placeholder="Designation"
                value={designation}
                onChange={(e) =>
                    setDesignation(e.target.value)
                }
            />

            <br />
            <br />

            <input
                className="login-input"
                type="password"
                placeholder="Password"
                value={password}
                onChange={(e) =>
                    setPassword(e.target.value)
                }
            />

            <br />
            <br />

            <input
                className="login-input"
                type="password"
                placeholder="Confirm Password"
                value={confirmPassword}
                onChange={(e) =>
                    setConfirmPassword(e.target.value)
                }
            />

            <br />
            <br />

            <select
                className="login-input"
                value={roleId}
                onChange={(e) =>
                    setRoleId(e.target.value)
                }
            >
                <option value="">
                    Select Role
                </option>

                <option value="5">
                    Employee
                </option>

                <option value="3">
                    Team Leader
                </option>

                <option value="2">
                    Manager
                </option>

                <option value="1">
                    Admin
                </option>

            </select>

            <br />
            <br />

            <select
                className="login-input"
                value={departmentId}
                onChange={(e) =>
                    setDepartmentId(e.target.value)
                }
            >
                <option value="">
                    Select Department
                </option>

                <option value="1">
                    Developer
                </option>

                <option value="3">
                    HR
                </option>

                <option value="4">
                    Finance
                </option>

                <option value="5">
                    Operations
                </option>

                <option value="6">
                    Testing
                </option>

            </select>

            <br />
            <br />

            <button
                className="login-button"
                onClick={handleSignup}
            >
                Create Account
            </button>

        </AuthCard>

    );
}

export default SignupPage;