import React, { useEffect, useState } from "react";
import { getAllLeaves } from "../services/leaveService";
import "../styles/AllLeavesPage.css";

function AllLeavesPage() {

    const [leaves, setLeaves] = useState([]);

    useEffect(() => {
        loadLeaves();
    }, []);

    const loadLeaves = async () => {

        try {

            const data = await getAllLeaves();

            setLeaves(data);

        } catch (error) {

            console.error(error);
            alert("Unable to load leaves.");
        }
    };

    return (

        <div className="all-leaves-container">

            <h1>All Leave </h1>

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

export default AllLeavesPage;