import React, { useEffect, useState } from "react";
import { getAllTimesheets } from "../services/timesheetService";
import "../styles/AllTimesheetsPage.css";

function AllTimesheetsPage() {

    const [timesheets, setTimesheets] = useState([]);

    useEffect(() => {
        loadTimesheets();
    }, []);

    const loadTimesheets = async () => {

        try {

            const data = await getAllTimesheets();

            setTimesheets(data);

        } catch (error) {

            console.error(error);

            alert("Unable to load timesheets.");
        }
    };

    return (

        <div className="all-timesheets-container">

            <h1>All Timesheets</h1>

            <table border="1" cellPadding="10">

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>Employee</th>
                        <th>Task</th>
                        <th>Work Date</th>
                        <th>Hours Worked</th>
                        <th>Description</th>
                        <th>Status</th>
                    </tr>

                </thead>

                <tbody>

                    {timesheets.map((timesheet) => (

                        <tr key={timesheet.timesheetId}>

                            <td>{timesheet.timesheetId}</td>
                            <td>{timesheet.employee?.employeeName}</td>
                            <td>{timesheet.task?.taskName}</td>
                            <td>{timesheet.workDate}</td>
                            <td>{timesheet.hoursWorked}</td>
                            <td>{timesheet.taskDescription}</td>
                            <td>{timesheet.status}</td>

                        </tr>

                    ))}

                </tbody>

            </table>

        </div>

    );
}

export default AllTimesheetsPage;