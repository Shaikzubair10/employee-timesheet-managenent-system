import React, { useEffect, useState } from "react";
import { getPendingTimesheets } from "../services/timesheetService";
import "../styles/PendingTimesheetsPage.css";

function PendingTimesheetsPage() {

    const [timesheets, setTimesheets] = useState([]);

    useEffect(() => {
        loadPendingTimesheets();
    }, []);

    const loadPendingTimesheets = async () => {

        try {

            const data = await getPendingTimesheets();

            setTimesheets(data);

        } catch (error) {

            console.error(error);

            alert("Unable to load pending timesheets.");
        }
    };

    return (

        <div className="pending-timesheets-container">

            <h1>Pending Timesheets</h1>

            <table border="1" cellPadding="10">

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>Employee</th>
                        <th>Task</th>
                        <th>Work Date</th>
                        <th>Hours</th>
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

export default PendingTimesheetsPage;