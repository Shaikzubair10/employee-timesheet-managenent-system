import React, { useEffect, useState } from "react";
import { getManagerLeaves } from "../services/leaveService";
import "../styles/MyLeaves.css";

function ManagerLeavesPage() {

    const [leaves, setLeaves] = useState([]);

    const loadManagerLeaves = async () => {

        try {

            const data = await getManagerLeaves();

            setLeaves(data);

        } catch (error) {

            console.error(error);
        }
    };

    useEffect(() => {
        loadManagerLeaves();
    }, []);

    return (

        <div className="my-leaves-container">

            <h1>Manager Leaves</h1>

            <table>

                <thead>

                    <tr>

                        <th>Leave ID</th>
                        <th>Employee</th>
                        <th>Leave Type</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                        <th>Reason</th>
                        <th>Status</th>
                        <th>Approved Date</th>

                    </tr>

                </thead>

                <tbody>

                    {leaves.map((leave) => (

                        <tr key={leave.leaveId}>

                            <td>{leave.leaveId}</td>
                            <td>{leave.employee.employeeName}</td>
                            <td>{leave.leaveType}</td>
                            <td>{leave.startDate}</td>
                            <td>{leave.endDate}</td>
                            <td>{leave.reason}</td>
                            <td>{leave.status}</td>
                            <td>{leave.approvedDate}</td>

                        </tr>

                    ))}

                </tbody>

            </table>

        </div>

    );
}

export default ManagerLeavesPage;