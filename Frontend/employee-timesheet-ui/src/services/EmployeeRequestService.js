import axios from "../api/axiosConfig";

const getToken = () => {

    return localStorage.getItem("token");

};

// GET PENDING REQUESTS
export const getPendingRequests = async () => {

    const response = await axios.get(
        "/requests/pending",
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;

};

// APPROVE REQUEST
export const approveRequest = async (requestId) => {

    const response = await axios.put(
        `/requests/${requestId}/approve`,
        {},
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;

};

// REJECT REQUEST
export const rejectRequest = async (requestId) => {

    const response = await axios.put(
        `/requests/${requestId}/reject`,
        {},
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;

};