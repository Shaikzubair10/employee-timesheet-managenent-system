import axios from "../api/axiosConfig";

// APPLY LEAVE
export const applyLeave = async (leaveData) => {

    const token = localStorage.getItem("token");

    const response = await axios.post(
        "/leaves",
        leaveData,
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// GET MY LEAVES
export const getMyLeaves = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/leaves/my",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// GET PENDING LEAVES
export const getPendingLeaves = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/leaves/pending",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// APPROVE LEAVE
export const approveLeave = async (id) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/leaves/approve/${id}`,
        {},
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// REJECT LEAVE
export const rejectLeave = async (id) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/leaves/reject/${id}`,
        {},
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};


export const getTeamLeaves = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/leaves/team",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

export const getManagerLeaves = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/leaves/manager",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// GET ALL LEAVES
export const getAllLeaves = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/leaves",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

