import axios from "../api/axiosConfig";

const getToken = () => {
    return localStorage.getItem("token");
};

// Get Logged-in Employee Profile
export const getMyProfile = async () => {

    const response = await axios.get(
        "/profile",
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// Update Logged-in Employee Profile
export const updateMyProfile = async (profileData) => {

    const response = await axios.put(
        "/profile",
        profileData,
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};