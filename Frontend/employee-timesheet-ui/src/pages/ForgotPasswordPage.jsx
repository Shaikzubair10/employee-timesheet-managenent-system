import { useState } from "react";
import { useNavigate } from "react-router-dom";

import {
    sendOtp,
    verifyOtp,
    resetPassword
} from "../services/forgotPasswordService";

import "../styles/ForgotPasswordPage.css";

function ForgotPasswordPage() {

    const navigate = useNavigate();

    const [email, setEmail] = useState("");
    const [otp, setOtp] = useState("");
    const [newPassword, setNewPassword] = useState("");

    const [otpSent, setOtpSent] = useState(false);
    const [otpVerified, setOtpVerified] = useState(false);

    const handleSendOtp = async () => {

        try {

            const message = await sendOtp(email);

            alert(message);

            setOtpSent(true);

        } catch (error) {

            alert(
                error.response?.data ||
                "Failed to send OTP"
            );
        }
    };

    const handleVerifyOtp = async () => {

        try {

            const message = await verifyOtp(
                email,
                otp
            );

            alert(message);

            setOtpVerified(true);

        } catch (error) {

            alert(
                error.response?.data ||
                "Invalid OTP"
            );
        }
    };

    const handleResetPassword = async () => {

        try {

            const message = await resetPassword(
                email,
                newPassword
            );

            alert(message);

            navigate("/");

        } catch (error) {

            alert(
                error.response?.data ||
                "Password reset failed"
            );
        }
    };

    return (

        <div className="forgot-password-container">

            <h1>
                Forgot Password
            </h1>

            <input
                type="email"
                placeholder="Enter Email"
                value={email}
                disabled={otpSent}
                onChange={(e) =>
                    setEmail(e.target.value)
                }
            />

            {!otpSent && (

                <button
                    onClick={handleSendOtp}
                >
                    Send OTP
                </button>

            )}

            {otpSent && (

                <>

                    <input
                        type="text"
                        placeholder="Enter OTP"
                        value={otp}
                        disabled={otpVerified}
                        onChange={(e) =>
                            setOtp(e.target.value)
                        }
                    />

                    {!otpVerified && (

                        <button
                            onClick={handleVerifyOtp}
                        >
                            Verify OTP
                        </button>

                    )}

                </>

            )}

            {otpVerified && (

                <>

                    <input
                        type="password"
                        placeholder="Enter New Password"
                        value={newPassword}
                        onChange={(e) =>
                            setNewPassword(
                                e.target.value
                            )
                        }
                    />

                    <button
                        onClick={handleResetPassword}
                    >
                        Reset Password
                    </button>

                </>

            )}

        </div>

    );
}

export default ForgotPasswordPage;