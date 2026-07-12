import { useEffect, useState } from "react";
import { createTimesheet } from "../services/timesheetService";
import { getTasksByEmployee } from "../services/taskService";
import "../styles/SubmitTimesheetPage.css";

function SubmitTimesheetPage() {

    const [workDate, setWorkDate] = useState("");

    const [hoursWorked, setHoursWorked] = useState("");

    const [taskDescription, setTaskDescription] = useState("");

    const [taskId, setTaskId] = useState("");

    const [tasks, setTasks] = useState([]);

    const employeeId =
        localStorage.getItem("employeeId");

    useEffect(() => {

        loadTasks();

    }, []);

    const loadTasks = async () => {

        try {

            const response =
                await getTasksByEmployee(employeeId);

            setTasks(response);

        } catch (error) {

            console.error(error);

            alert("Unable to Load Tasks");
        }
    };
    const handleSubmit = async () => {

        try {

            await createTimesheet({

                workDate,

                hoursWorked: Number(hoursWorked),

                taskDescription,

                taskId: Number(taskId)

            });

            alert("Timesheet Submitted Successfully");

            setWorkDate("");
            setHoursWorked("");
            setTaskDescription("");
            setTaskId("");

        } catch (error) {

            console.error(error);

            alert("Failed To Submit Timesheet");
        }
    };

    return (

        <div className="submit-timesheet-container">

            <h1 className="page-title">

                Submit Today's Timesheet

            </h1>

            <input
                type="date"
                value={workDate}
                onChange={(e) =>
                    setWorkDate(e.target.value)
                }
            />

            <br />
            <br />

            <select
                value={taskId}
                onChange={(e) =>
                    setTaskId(e.target.value)
                }
            >

                <option value="">

                    Select Task

                </option>

                {
                    tasks.map((task) => (

                        <option
                            key={task.taskId}
                            value={task.taskId}
                        >

                            {task.taskName}

                        </option>

                    ))
                }

            </select>

            <br />
            <br />

            <input
                type="number"
                placeholder="Hours Worked"
                value={hoursWorked}
                onChange={(e) =>
                    setHoursWorked(e.target.value)
                }
            />

            <br />
            <br />

            <textarea
                placeholder="Task Description"
                value={taskDescription}
                onChange={(e) =>
                    setTaskDescription(
                        e.target.value
                    )
                }
            />

            <br />
            <br />

            <button
                onClick={handleSubmit}
            >

                Submit Timesheet

            </button>

        </div>

    );

}

export default SubmitTimesheetPage;