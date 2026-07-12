import { useState } from "react";
import { createTask } from "../services/taskService";
import "../styles/CreateTaskPage.css";

function CreateTaskPage() {

    const [taskName, setTaskName] = useState("");

    const [description, setDescription] = useState("");

    const [startDate, setStartDate] = useState("");

    const [endDate, setEndDate] = useState("");

    const [estimatedHours, setEstimatedHours] = useState("");

    const [priority, setPriority] = useState("HIGH");

    const [assignedBy, setAssignedBy] = useState("");

    const [assignedTo, setAssignedTo] = useState("");

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {

            const taskData = {

                taskName,

                description,

                startDate,

                endDate,

                estimatedHours: Number(
                    estimatedHours
                ),

                completedHours: 0,

                status: "ASSIGNED",

                priority,

                assignedBy: {
                    employeeId: Number(
                        assignedBy
                    )
                },

                assignedTo: {
                    employeeId: Number(
                        assignedTo
                    )
                }

            };

            await createTask(taskData);

            alert("Task Created Successfully");

            setTaskName("");

            setDescription("");

            setStartDate("");

            setEndDate("");

            setEstimatedHours("");

            setPriority("HIGH");

            setAssignedBy("");

            setAssignedTo("");

        } catch (error) {

            console.error(error);

            alert("Failed To Create Task");
        }

    };

    return (

        <div className="create-task-container">

            <div className="create-task-card">

                <h1>Create Task</h1>

                <form onSubmit={handleSubmit}>

                    <input
                        type="text"
                        placeholder="Task Name"
                        value={taskName}
                        onChange={(e) =>
                            setTaskName(e.target.value)
                        }
                        required
                    />

                    <textarea
                        placeholder="Task Description"
                        value={description}
                        onChange={(e) =>
                            setDescription(e.target.value)
                        }
                        required
                    />

                    <input
                        type="date"
                        value={startDate}
                        onChange={(e) =>
                            setStartDate(e.target.value)
                        }
                        required
                    />

                    <input
                        type="date"
                        value={endDate}
                        onChange={(e) =>
                            setEndDate(e.target.value)
                        }
                        required
                    />

                    <input
                        type="number"
                        placeholder="Estimated Hours"
                        value={estimatedHours}
                        onChange={(e) =>
                            setEstimatedHours(
                                e.target.value
                            )
                        }
                        required
                    />
                    <select
                        value={priority}
                        onChange={(e) =>
                            setPriority(e.target.value)
                        }
                    >
                        <option value="HIGH">
                            HIGH
                        </option>

                        <option value="MEDIUM">
                            MEDIUM
                        </option>

                        <option value="LOW">
                            LOW
                        </option>

                    </select>

                    <input
                        type="number"
                        placeholder="Assigned By (Manager ID)"
                        value={assignedBy}
                        onChange={(e) =>
                            setAssignedBy(e.target.value)
                        }
                        required
                    />

                    <input
                        type="number"
                        placeholder="Assigned To (Employee ID)"
                        value={assignedTo}
                        onChange={(e) =>
                            setAssignedTo(e.target.value)
                        }
                        required
                    />

                    <button
                        type="submit"
                    >
                        Create Task
                    </button>

                </form>

            </div>

        </div>

    );

}

export default CreateTaskPage;