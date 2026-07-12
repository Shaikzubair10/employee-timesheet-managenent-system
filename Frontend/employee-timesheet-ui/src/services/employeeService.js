import axios from "../api/axiosConfig";

export const getAllEmployees = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/employees",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// PROMOTE EMPLOYEE TO TEAM LEADER
export const promoteToTeamLeader = async (employeeId) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/employees/${employeeId}/promote/teamleader`,
        {},
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// PROMOTE TEAM LEADER TO MANAGER
export const promoteToManager = async (employeeId) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/employees/${employeeId}/promote/manager`,
        {},
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// DEMOTE MANAGER TO TEAM LEADER
export const demoteToTeamLeader = async (employeeId) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/employees/${employeeId}/demote/teamleader`,
        {},
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// DEMOTE TEAM LEADER TO EMPLOYEE
export const demoteToEmployee = async (employeeId) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/employees/${employeeId}/demote/employee`,
        {},
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};