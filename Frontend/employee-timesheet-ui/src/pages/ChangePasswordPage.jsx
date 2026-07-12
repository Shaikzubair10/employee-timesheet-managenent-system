import React, { useState } from "react";
import { changePassword } from "../services/changePasswordService";
import "../styles/ChangePasswordPage.css";

function ChangePasswordPage() {

    const [formData, setFormData] = useState({
        currentPassword: "",
        newPassword: "",
        confirmPassword: ""
    });

    const handleChange = (e) => {

        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {

            const message =
                await changePassword(formData);

            alert(message);

            setFormData({
                currentPassword: "",
                newPassword: "",
                confirmPassword: ""
            });

        } catch (error) {

            console.error(error);

            alert(
                error.response?.data ||
                "Failed to Change Password"
            );
        }
    };

    return (

        <div className="change-password-container">

            <form
                className="change-password-form"
                onSubmit={handleSubmit}
            >

                <h2>Change Password</h2>

                <input
                    type="password"
                    name="currentPassword"
                    placeholder="Current Password"
                    value={formData.currentPassword}
                    onChange={handleChange}
                    required
                />

                <input
                    type="password"
                    name="newPassword"
                    placeholder="New Password"
                    value={formData.newPassword}
                    onChange={handleChange}
                    required
                />

                <input
                    type="password"
                    name="confirmPassword"
                    placeholder="Confirm Password"
                    value={formData.confirmPassword}
                    onChange={handleChange}
                    required
                />

                <button type="submit">
                    Change Password
                </button>

            </form>

        </div>
    );
}

export default ChangePasswordPage;