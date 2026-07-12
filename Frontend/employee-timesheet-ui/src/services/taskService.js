import axios from "../api/axiosConfig";

// CREATE TASK
export const createTask = async (taskData) => {

    const token = localStorage.getItem("token");

    const response = await axios.post(
        "/tasks",
        taskData,
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// GET ALL TASKS
export const getAllTasks = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/tasks",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// GET PENDING TASKS
export const getPendingTasks = async () => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        "/tasks/pending",
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// GET TASKS BY EMPLOYEE
export const getTasksByEmployee = async (employeeId) => {

    const token = localStorage.getItem("token");

    const response = await axios.get(
        `/tasks/employee/${employeeId}`,
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};

// UPDATE TASK PROGRESS
export const updateTaskProgress = async (
    taskId,
    completedHours,
    status
) => {

    const token = localStorage.getItem("token");

    const response = await axios.put(
        `/tasks/${taskId}/progress`,
        {
            completedHours,
            status
        },
        {
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    return response.data;
};