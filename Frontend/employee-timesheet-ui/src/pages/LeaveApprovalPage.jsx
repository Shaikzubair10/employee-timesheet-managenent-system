import React, { useEffect, useState } from "react";
import {
    getPendingLeaves,
    approveLeave,
    rejectLeave
} from "../services/leaveService";

import "../styles/LeaveApprovalPage.css";

function LeaveApprovalPage() {

    const [leaves, setLeaves] = useState([]);

    useEffect(() => {
        loadPendingLeaves();
    }, []);

    const loadPendingLeaves = async () => {

        try {

            const data = await getPendingLeaves();

            setLeaves(data);

        } catch (error) {

            if (error.response?.status === 403) {

                alert("Unauthorized User");

                window.location.href = "/employee-dashboard";
                return;
            }

            console.error(error);

            alert("Unable to load pending leave requests.");
        }
    };

    const handleApprove = async (id) => {

        try {

            await approveLeave(id);

            alert("Leave Approved Successfully");

            loadPendingLeaves();

        } catch (error) {

            if (error.response?.status === 403) {

                alert("Unauthorized User");

                window.location.href = "/employee-dashboard";
                return;
            }

            console.error(error);

            alert("Unable to approve leave.");
        }
    };

    const handleReject = async (id) => {

        try {

            await rejectLeave(id);

            alert("Leave Rejected Successfully");

            loadPendingLeaves();

        } catch (error) {

            if (error.response?.status === 403) {

                alert("Unauthorized User");

                window.location.href = "/employee-dashboard";
                return;
            }

            console.error(error);

            alert("Unable to reject leave.");
        }
    };

    return (

        <div className="leave-approval-container">

            <h1 className="leave-title">
                Pending Leave Requests
            </h1>

            <table className="leave-table">

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>Employee</th>
                        <th>Leave Type</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                        <th>Reason</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>

                </thead>

                <tbody>

                    {leaves.length > 0 ? (

                        leaves.map((leave) => (

                            <tr key={leave.leaveId}>

                                <td>{leave.leaveId}</td>

                                <td>{leave.employee?.employeeName}</td>

                                <td>{leave.leaveType}</td>

                                <td>{leave.startDate}</td>

                                <td>{leave.endDate}</td>

                                <td>{leave.reason}</td>

                                <td>{leave.status}</td>

                                <td>

                                    <button
                                        className="approve-btn"
                                        onClick={() => handleApprove(leave.leaveId)}
                                    >
                                        Approve
                                    </button>

                                    <button
                                        className="reject-btn"
                                        onClick={() => handleReject(leave.leaveId)}
                                    >
                                        Reject
                                    </button>

                                </td>

                            </tr>

                        ))

                    ) : (

                        <tr>

                            <td colSpan="8">
                                No Pending Leave Requests
                            </td>

                        </tr>

                    )}

                </tbody>

            </table>

        </div>

    );
}

export default LeaveApprovalPage;