import axios from "axios";

const API_URL = "http://localhost:8080/notifications";

const getToken = () => {
    return localStorage.getItem("token");
};

export const getMyNotifications = async () => {

    const response = await axios.get(API_URL, {
        headers: {
            Authorization: `Bearer ${getToken()}`
        }
    });

    return response.data;
};

export const getUnreadCount = async () => {

    const response = await axios.get(
        `${API_URL}/unread-count`,
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};