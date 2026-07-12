import axios from "../api/axiosConfig";

// CREATE TIMESHEET
export const createTimesheet = async (timesheetData) => {

    const token = localStorage.getItem("token");

    const response = await axios.post(
        "/timesheets",
        timesheetData,
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// GET EMPLOYEE TIMESHEETS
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

// GET PENDING TIMESHEETS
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

// APPROVE TIMESHEET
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

// REJECT TIMESHEET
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

// GET ALL TIMESHEETS
export const getAllTimesheets = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/timesheets",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};