import React, { useEffect, useState } from "react";
import { getPendingLeaves } from "../services/leaveService";
import "../styles/AllLeavesPage.css";

function PendingLeavesPage() {

    const [leaves, setLeaves] = useState([]);

    useEffect(() => {
        loadPendingLeaves();
    }, []);

    const loadPendingLeaves = async () => {

        try {

            const data = await getPendingLeaves();

            setLeaves(data);

        } catch (error) {

            console.error(error);
            alert("Unable to load pending leaves.");
        }
    };

    return (

        <div className="all-leaves-container">

            <h1>Pending Leave </h1>

            <table className="all-leaves-table">

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>Employee</th>
                        <th>Leave Type</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                        <th>Reason</th>
                        <th>Status</th>
                    </tr>

                </thead>

                <tbody>

                    {leaves.map((leave) => (

                        <tr key={leave.leaveId}>

                            <td>{leave.leaveId}</td>

                            <td>{leave.employee?.employeeName}</td>

                            <td>{leave.leaveType}</td>

                            <td>{leave.startDate}</td>

                            <td>{leave.endDate}</td>

                            <td>{leave.reason}</td>

                            <td>{leave.status}</td>

                        </tr>

                    ))}

                </tbody>

            </table>

        </div>

    );
}

export default PendingLeavesPage;