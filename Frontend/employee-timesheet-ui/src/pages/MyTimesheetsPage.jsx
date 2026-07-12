import { useEffect, useState } from "react";
import { getEmployeeTimesheets } from "../services/myTimesheetService";
import "../styles/MyTimesheetsPage.css";

function MyTimesheetsPage() {

    const employeeId = localStorage.getItem("employeeId");

    const [timesheets, setTimesheets] = useState([]);
    useEffect(() => {
    loadTimesheets();
}, []);

    const loadTimesheets = async () => {

        try {

            const data =
                await getEmployeeTimesheets(employeeId);

            setTimesheets(data);

        } catch (error) {

            console.error(error);

            alert("Failed To Load Timesheets");
        }
    };

    return (

        <div className="timesheets-container">

            <h1>My Timesheets</h1>



            <table>

                <thead>

                    <tr>

                        <th>ID</th>
                        <th>Date</th>
                        <th>Hours</th>
                        <th>Task Description</th>
                        <th>Status</th>
                        <th>Approved Date</th>

                    </tr>

                </thead>

                <tbody>

                    {timesheets.map((timesheet) => (

                        <tr key={timesheet.timesheetId}>

                            <td>{timesheet.timesheetId}</td>

                            <td>{timesheet.workDate}</td>

                            <td>{timesheet.hoursWorked}</td>

                            <td>{timesheet.taskDescription}</td>

                            <td className={
                                 timesheet.status === "APPROVED"
                                 ? "status-approved"
                                 : timesheet.status === "REJECTED"
                                 ? "status-rejected"
                                 : "status-submitted"
                                 }>
    {timesheet.status}
</td>

                            <td>
                                {timesheet.approvedDate || "-"}
                            </td>

                        </tr>

                    ))}

                </tbody>

            </table>

        </div>
    );
}

export default MyTimesheetsPage;