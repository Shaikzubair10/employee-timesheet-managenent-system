import React, { useEffect, useState } from "react";

import {
    getPendingRequests,
    approveRequest,
    rejectRequest
} from "../services/employeeRequestService";

function EmployeeRequestPage() {

    const [requests, setRequests] = useState([]);

    useEffect(() => {
        loadRequests();
    }, []);

    const loadRequests = async () => {

        try {

            const data = await getPendingRequests();

            setRequests(data);

        } catch (error) {

            console.error(error);

            alert("Unable to load requests.");
        }
    };

    const handleApprove = async (id) => {

        try {

            await approveRequest(id);

            alert("Employee Approved");

            loadRequests();

        } catch (error) {

            console.error(error);

            alert("Approval Failed");
        }
    };

    const handleReject = async (id) => {

        try {

            await rejectRequest(id);

            alert("Employee Rejected");

            loadRequests();

        } catch (error) {

            console.error(error);

            alert("Reject Failed");
        }
    };

    return (

        <div style={{ padding: "30px" }}>

            <h1>Pending Employee Requests</h1>

            <table
                border="1"
                cellPadding="10"
                style={{
                    width: "100%",
                    borderCollapse: "collapse"
                }}
            >

                <thead>

                    <tr>

                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Role ID</th>
                        <th>Department ID</th>
                        <th>Action</th>

                    </tr>

                </thead>

                <tbody>

                    {requests.map((request) => (

                        <tr key={request.requestId}>

                            <td>{request.requestId}</td>

                            <td>{request.employeeName}</td>

                            <td>{request.email}</td>

                            <td>{request.roleId}</td>

                            <td>{request.departmentId}</td>

                            <td>

                                <button
                                    onClick={() =>
                                        handleApprove(request.requestId)
                                    }
                                >
                                    Approve
                                </button>

                                &nbsp;

                                <button
                                    onClick={() =>
                                        handleReject(request.requestId)
                                    }
                                >
                                    Reject
                                </button>

                            </td>

                        </tr>

                    ))}

                </tbody>

            </table>

        </div>

    );
}

export default EmployeeRequestPage;