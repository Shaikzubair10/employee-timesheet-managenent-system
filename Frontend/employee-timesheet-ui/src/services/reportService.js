import axios from "../api/axiosConfig";

const getToken = () => {
    return localStorage.getItem("token");
};

// ================= ADMIN DASHBOARD REPORT =================
export const getDashboardReport = async () => {

    const response = await axios.get(
        "/reports/dashboard",
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= TEAM LEADER DASHBOARD REPORT =================
export const getTeamLeaderDashboardReport = async () => {

    const response = await axios.get(
        "/reports/teamleader/dashboard",
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= EMPLOYEE HOURS REPORT =================
export const getEmployeeHoursReport = async (employeeId) => {

    const response = await axios.get(
        `/reports/employee/${employeeId}/hours`,
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= EMPLOYEE TIMESHEETS =================
export const getEmployeeTimesheetsReport = async (employeeId) => {

    const response = await axios.get(
        `/reports/employee/${employeeId}/timesheets`,
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= EMPLOYEE TASKS =================
export const getEmployeeTasksReport = async (employeeId) => {

    const response = await axios.get(
        `/reports/employee/${employeeId}/tasks`,
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= EMPLOYEE LEAVES =================
export const getEmployeeLeavesReport = async (employeeId) => {

    const response = await axios.get(
        `/reports/employee/${employeeId}/leaves`,
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= PENDING TIMESHEETS =================
export const getPendingTimesheetsReport = async () => {

    const response = await axios.get(
        "/reports/timesheets/pending",
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= PENDING TASKS =================
export const getPendingTasksReport = async () => {

    const response = await axios.get(
        "/reports/tasks/pending",
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= PENDING LEAVES =================
export const getPendingLeavesReport = async () => {

    const response = await axios.get(
        "/reports/leaves/pending",
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

// ================= EMPLOYEE FULL REPORT =================
export const getEmployeeFullReport = async (employeeId) => {

    const response = await axios.get(
        `/reports/employee/${employeeId}/full-report`,
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};

export const getManagerDashboardReport = async () => {

    const response = await axios.get(
        "/reports/manager/dashboard",
        {
            headers: {
                Authorization: `Bearer ${getToken()}`
            }
        }
    );

    return response.data;
};