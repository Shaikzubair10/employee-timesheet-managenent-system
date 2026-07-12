import React, { useEffect, useState } from "react";

import {
    getAllEmployees,
    promoteToTeamLeader,
    promoteToManager,
    demoteToTeamLeader,
    demoteToEmployee
} from "../services/employeeService";

function RoleManagementPage() {

    const [employees, setEmployees] = useState([]);

    useEffect(() => {
        loadEmployees();
    }, []);

    const loadEmployees = async () => {

        try {

            const data = await getAllEmployees();

            setEmployees(data);

        } catch (error) {

            console.error(error);

            alert("Unable to load employees.");
        }
    };

    // ================= PROMOTE =================

    const handlePromote = async (employee) => {

        try {

            const role =
                employee.role?.roleName?.toUpperCase();

            if (role === "EMPLOYEE") {

                await promoteToTeamLeader(employee.employeeId);

                alert("Employee promoted to Team Leader.");

            }

            else if (role === "TEAM_LEADER") {

                await promoteToManager(employee.employeeId);

                alert("Team Leader promoted to Manager.");

            }

            else if (role === "MANAGER") {

                alert("Manager cannot be promoted.");

                return;

            }

            else if (role === "ADMIN") {

                alert("Admin cannot be promoted.");

                return;

            }

            else {

                alert("Unknown role.");

                return;

            }

            loadEmployees();

        } catch (error) {

            console.error(error);

            alert("Promotion failed.");
        }
    };

    // ================= DEMOTE =================

    const handleDemote = async (employee) => {

        try {

            const role =
                employee.role?.roleName?.toUpperCase();

            if (role === "MANAGER") {

                await demoteToTeamLeader(employee.employeeId);

                alert("Manager demoted to Team Leader.");

            }

            else if (role === "TEAM_LEADER") {

                await demoteToEmployee(employee.employeeId);

                alert("Team Leader demoted to Employee.");

            }

            else if (role === "EMPLOYEE") {

                alert("Employee cannot be demoted.");

                return;

            }

            else if (role === "ADMIN") {

                alert("Admin cannot be demoted.");

                return;

            }

            else {

                alert("Unknown role.");

                return;

            }

            loadEmployees();

        } catch (error) {

            console.error(error);

            alert("Demotion failed.");
        }
    };

    return (

        <div style={{ padding: "30px" }}>

            <h1>Role Management</h1>

            <table
                border="1"
                cellPadding="12"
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

                        <th>Current Role</th>

                        <th>Actions</th>

                    </tr>

                </thead>

                <tbody>

                    {employees.map((employee) => (

                        <tr key={employee.employeeId}>

                            <td>{employee.employeeId}</td>

                            <td>{employee.employeeName}</td>

                            <td>{employee.email}</td>

                            <td>{employee.role?.roleName}</td>

                            <td>

                                <button
                                    onClick={() =>
                                        handlePromote(employee)
                                    }
                                >
                                    Promote
                                </button>

                                &nbsp;

                                <button
                                    onClick={() =>
                                        handleDemote(employee)
                                    }
                                >
                                    Demote
                                </button>

                            </td>

                        </tr>

                    ))}

                </tbody>

            </table>

        </div>

    );
}

export default RoleManagementPage;