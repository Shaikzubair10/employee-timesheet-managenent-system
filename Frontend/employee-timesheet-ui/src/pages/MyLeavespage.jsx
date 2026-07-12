import React, { useEffect, useState } from "react";
import { useSearchParams } from "react-router-dom";
import { getMyLeaves } from "../services/leaveService";
import "../styles/MyLeaves.css";

function MyLeavesPage() {

    const [leaves, setLeaves] = useState([]);

    const [searchParams] = useSearchParams();

    const status = searchParams.get("status");

    useEffect(() => {
        loadLeaves();
    }, []);

    const loadLeaves = async () => {

        try {

            const data = await getMyLeaves();

            if (status === "PENDING") {

                setLeaves(
                    data.filter(
                        (leave) => leave.status === "PENDING"
                    )
                );

            } else {

                setLeaves(data);

            }

        } catch (error) {

            console.error(error);
        }
    };

    return (

        <div className="my-leaves-container">

            <h1>My Leaves</h1>

            <table>

                <thead>

                    <tr>

                        <th>ID</th>
                        <th>Leave Type</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                        <th>Reason</th>
                        <th>Status</th>
                        <th>Approved Date</th>

                    </tr>

                </thead>

                <tbody>

                    {leaves.length === 0 ? (

                        <tr>

                            <td
                                colSpan="7"
                                style={{ textAlign: "center" }}
                            >
                                No Pending Leaves Found
                            </td>

                        </tr>

                    ) : (

                        leaves.map((leave) => (

                            <tr key={leave.leaveId}>

                                <td>{leave.leaveId}</td>
                                <td>{leave.leaveType}</td>
                                <td>{leave.startDate}</td>
                                <td>{leave.endDate}</td>
                                <td>{leave.reason}</td>
                                <td>{leave.status}</td>
                                <td>{leave.approvedDate || "-"}</td>

                            </tr>

                        ))

                    )}

                </tbody>

            </table>

        </div>

    );
}

export default MyLeavesPage;