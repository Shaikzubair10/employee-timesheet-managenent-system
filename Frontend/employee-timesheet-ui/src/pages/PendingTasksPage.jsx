import React, { useEffect, useState } from "react";
import { getPendingTasks } from "../services/taskService";
import "../styles/PendingTasksPage.css";

function PendingTasksPage() {

    const [tasks, setTasks] = useState([]);

    useEffect(() => {
        loadTasks();
    }, []);

    const loadTasks = async () => {

        try {

            const data = await getPendingTasks();

            setTasks(data);

        } catch (error) {

            console.error(error);

            alert("Unable to load pending tasks.");
        }
    };

    return (

        <div className="pending-tasks-container">

            <h1>Pending Tasks</h1>

            <table border="1" cellPadding="10">

                <thead>

                    <tr>

                        <th>ID</th>
                        <th>Task Name</th>
                        <th>Description</th>
                        <th>Assigned To</th>
                        <th>Assigned By</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                        <th>Estimated Hours</th>
                        <th>Completed Hours</th>
                        <th>Priority</th>
                        <th>Status</th>

                    </tr>

                </thead>

                <tbody>

                    {tasks.map((task) => (

                        <tr key={task.taskId}>

                            <td>{task.taskId}</td>
                            <td>{task.taskName}</td>
                            <td>{task.description}</td>
                            <td>{task.assignedTo?.employeeName}</td>
                            <td>{task.assignedBy?.employeeName}</td>
                            <td>{task.startDate}</td>
                            <td>{task.endDate}</td>
                            <td>{task.estimatedHours}</td>
                            <td>{task.completedHours}</td>
                            <td>{task.priority}</td>
                            <td>{task.status}</td>

                        </tr>

                    ))}

                </tbody>

            </table>

        </div>

    );
}

export default PendingTasksPage;