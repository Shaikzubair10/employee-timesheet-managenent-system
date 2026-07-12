import axios from "../api/axiosConfig";

export const getEmployeeTimesheets = async (employeeId) => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        `/timesheets/employee/${employeeId}`,
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

export const getPendingTimesheets = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/timesheets/pending",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

export const approveTimesheet = async (id) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/timesheets/approve/${id}`,
        {},
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

export const rejectTimesheet = async (id) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/timesheets/reject/${id}`,
        {},
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};