import { useEffect, useState } from "react";
import { useSearchParams } from "react-router-dom";
import {
    getTasksByEmployee,
    updateTaskProgress
} from "../services/taskService";
import "../styles/MyTaskPage.css";

function MyTaskPage() {

    const [tasks, setTasks] = useState([]);
    const [searchParams] = useSearchParams();

    const status = searchParams.get("status");

    const employeeId =
        localStorage.getItem("employeeId");

useEffect(() => {

    loadTasks();

}, [status]);

    const loadTasks = async () => {

        try {

            const response =
                await getTasksByEmployee(
                    employeeId
                );

            if (status === "PENDING") {

    setTasks(
        response.filter(
            (task) =>
                task.status === "ASSIGNED" ||
                task.status === "IN_PROGRESS"
        )
    );

} else if (status === "COMPLETED") {

    setTasks(
        response.filter(
            (task) =>
                task.status === "COMPLETED"
        )
    );

} else {

    setTasks(response);

}

        } catch (error) {

            console.error(error);

            alert("Unable to Load Tasks");
        }
    };

    const updateProgress = async (
        taskId,
        completedHours,
        status
    ) => {

        try {

            await updateTaskProgress(
                taskId,
                completedHours,
                status
            );

            alert("Task Updated Successfully");

            loadTasks();

        } catch (error) {

            console.error(error);

            alert("Failed To Update Task");
        }
    };

    return (

        <div className="my-task-container">

            <h1 className="page-title">

                My Tasks

            </h1>

            {
                tasks.length === 0 ?

                    <h2>No Tasks Assigned</h2>

                    :

                    tasks.map((task) => (

                        <div
                            key={task.taskId}
                            className="task-card"
                        >

                            <h2>

                                {task.taskName}

                            </h2>

                            <p>

                                <strong>Description :</strong>

                                {task.description}

                            </p>

                            <p>

                                <strong>Start Date :</strong>

                                {task.startDate}

                            </p>

                            <p>

                                <strong>End Date :</strong>

                                {task.endDate}

                            </p>

                            <p>

                                <strong>Priority :</strong>

                                {task.priority}

                            </p>

                            <p>

                                <strong>Status :</strong>

                                {task.status}

                            </p>

                            <p>

                                <strong>Estimated Hours :</strong>

                                {task.estimatedHours}

                            </p>

                            <p>

                                <strong>Completed Hours :</strong>

                                {task.completedHours}

                            </p>

                            <input

                                type="number"

                                placeholder="Completed Hours"

                                id={
                                    "hours" + task.taskId
                                }

                            />

                            <br />

                            <br />

                            <select

                                id={
                                    "status" + task.taskId
                                }

                            >

                                <option value="ASSIGNED">

                                    ASSIGNED

                                </option>

                                <option value="IN_PROGRESS">

                                    IN_PROGRESS

                                </option>

                                <option value="COMPLETED">

                                    COMPLETED

                                </option>

                            </select>

                            <br />

                            <br />

                            <button
                                className="update-button"
                                onClick={() =>
                                    updateProgress(
                                        task.taskId,
                                        Number(
                                            document.getElementById(
                                                "hours" + task.taskId
                                            ).value
                                        ),
                                        document.getElementById(
                                            "status" + task.taskId
                                        ).value
                                    )
                                }
                            >
                                Update Progress
                            </button>

                        </div>

                    ))

            }

        </div>

    );

}

export default MyTaskPage;