import axios from "../api/axiosConfig";

export const getAdminDashboard = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/dashboard/admin",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

export const getManagerDashboard = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/dashboard/manager-new",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

export const getTeamLeaderDashboard = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/dashboard/teamleader-new",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

export const getEmployeeDashboard = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/dashboard/employee-new",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};