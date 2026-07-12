import axios from "../api/axiosConfig";

export const changePassword = async (passwordData) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        "/profile/change-password",
        passwordData,
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};