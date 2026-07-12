import { useState } from "react";
import { createTimesheet } from "../services/timesheetService";
import "../styles/TimesheetPage.css";

function TimesheetPage() {

    const [employeeId, setEmployeeId] = useState("");
    const [workDate, setWorkDate] = useState("");
    const [hoursWorked, setHoursWorked] = useState("");
    const [taskDescription, setTaskDescription] = useState("");

    const handleSubmit = async () => {

        try {

            const timesheetData = {

                workDate: workDate,

                hoursWorked: Number(hoursWorked),

                taskDescription: taskDescription,

                employee: {
                    employeeId: Number(employeeId)
                }
            };

            await createTimesheet(timesheetData);

            alert("Timesheet Submitted Successfully");

            setEmployeeId("");
            setWorkDate("");
            setHoursWorked("");
            setTaskDescription("");

        } catch (error) {

            console.error(error);

            alert("Failed To Submit Timesheet");
        }
    };

    return (

        <div className="timesheet-container">

            <h1>Submit Timesheet</h1>

            <input
                type="number"
                placeholder="Employee ID"
                value={employeeId}
                onChange={(e) =>
                    setEmployeeId(e.target.value)
                }
            />

            <input
                type="date"
                value={workDate}
                onChange={(e) =>
                    setWorkDate(e.target.value)
                }
            />

            <input
                type="number"
                placeholder="Hours Worked"
                value={hoursWorked}
                onChange={(e) =>
                    setHoursWorked(e.target.value)
                }
            />

            <textarea
                placeholder="Task Description"
                value={taskDescription}
                onChange={(e) =>
                    setTaskDescription(e.target.value)
                }
            />

            <button onClick={handleSubmit}>
                Submit Timesheet
            </button>

        </div>
    );
}

export default TimesheetPage;