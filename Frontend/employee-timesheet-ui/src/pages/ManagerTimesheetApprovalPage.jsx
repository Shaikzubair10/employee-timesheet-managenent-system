import React, { useEffect, useState } from "react";

import {
    getPendingTimesheets,
    approveTimesheet,
    rejectTimesheet
} from "../services/timesheetService";

import "../styles/ManagerTimesheetApproval.css";

function ManagerTimesheetApprovalPage() {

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

    const handleApprove = async (id) => {

        try {

            await approveTimesheet(id);

            alert("Timesheet Approved Successfully");

            loadPendingTimesheets();

        } catch (error) {

            console.error(error);

            alert("Approval Failed");
        }
    };

    const handleReject = async (id) => {

        try {

            await rejectTimesheet(id);

            alert("Timesheet Rejected Successfully");

            loadPendingTimesheets();

        } catch (error) {

            console.error(error);

            alert("Rejection Failed");
        }
    };

    return (

        <div className="approval-container">

            <h1>Pending Timesheets</h1>

            <table>

                <thead>

                    <tr>

                        <th>ID</th>
                        <th>Employee</th>
                        <th>Date</th>
                        <th>Hours</th>
                        <th>Task Description</th>
                        <th>Status</th>
                        <th>Actions</th>

                    </tr>

                </thead>

                <tbody>

                    {timesheets.length > 0 ? (

                        timesheets.map((timesheet) => (

                            <tr key={timesheet.timesheetId}>

                                <td>{timesheet.timesheetId}</td>

                                <td>
                                    {timesheet.employee?.employeeName}
                                </td>

                                <td>{timesheet.workDate}</td>

                                <td>{timesheet.hoursWorked}</td>

                                <td>{timesheet.taskDescription}</td>

                                <td>{timesheet.status}</td>

                                <td>

                                    <button
                                        className="approve-btn"
                                        onClick={() =>
                                            handleApprove(
                                                timesheet.timesheetId
                                            )
                                        }
                                    >
                                        Approve
                                    </button>

                                    <button
                                        className="reject-btn"
                                        onClick={() =>
                                            handleReject(
                                                timesheet.timesheetId
                                            )
                                        }
                                    >
                                        Reject
                                    </button>

                                </td>

                            </tr>

                        ))

                    ) : (

                        <tr>

                            <td colSpan="7">
                                No Pending Timesheets
                            </td>

                        </tr>

                    )}

                </tbody>

            </table>

        </div>

    );
}

export default ManagerTimesheetApprovalPage;