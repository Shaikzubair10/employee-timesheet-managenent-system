import axios from "../api/axiosConfig";

// SEND OTP
export const sendOtp = async (email) => {

    const response = await axios.post(
        "/forgot-password/send-otp",
        { email }
    );

    return response.data;
};

// VERIFY OTP
export const verifyOtp = async (email, otp) => {

    const response = await axios.post(
        "/forgot-password/verify-otp",
        {
            email,
            otp
        }
    );

    return response.data;
};

// RESET PASSWORD
export const resetPassword = async (
    email,
    newPassword
) => {

    const response = await axios.post(
        "/forgot-password/reset-password",
        {
            email,
            newPassword
        }
    );

    return response.data;
};