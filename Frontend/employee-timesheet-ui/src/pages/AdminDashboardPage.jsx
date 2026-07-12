import React, { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { getAdminDashboard } from "../services/dashboardService";
import "../styles/AdminDashboard.css";

import {
    FaTasks,
    FaClipboardList,
    FaCalendarAlt
} from "react-icons/fa";

import { MdPendingActions } from "react-icons/md";
import { BiCalendarCheck } from "react-icons/bi";

function AdminDashboardPage() {

    const [dashboard, setDashboard] = useState(null);

    const navigate = useNavigate();

    const employeeName =
        localStorage.getItem("employeeName");

    useEffect(() => {
        loadDashboard();
    }, []);

    const loadDashboard = async () => {

        try {

            const data = await getAdminDashboard();

            setDashboard(data);

        } catch (error) {

            console.error(error);

            alert("Unable to load dashboard.");
        }
    };

    const handleLogout = () => {

        localStorage.removeItem("token");
        localStorage.removeItem("employeeId");
        localStorage.removeItem("employeeName");
        localStorage.removeItem("role");

        navigate("/");
    };

    if (!dashboard) {

        return <h2>Loading...</h2>;
    }

    return (

        <div className="dashboard-container">

            <h1 className="dashboard-title">

                Welcome, {employeeName}

            </h1>

            {/* Navigation Bar */}

            <div className="dashboard-navbar">

                <Link to="/role-management">
                    Role Management
                </Link>

                <Link to="/employee-requests">
                    Approve Employees
                </Link>

                <Link to="/reports">
                    Reports
                </Link>

                <Link to="/profile">
                    Profile
                </Link>

                <Link to="/change-password">
                    Change Password
                </Link>

                <button
                    onClick={handleLogout}
                    className="logout-btn"
                >
                    Logout
                </button>

            </div>

            <div className="dashboard-grid">

                <Link
                    to="/all-tasks"
                    className="dashboard-card"
                >
                    <FaTasks
                        size={40}
                        color="#2563eb"
                    />
                    <h3>Total Tasks</h3>
                </Link>

                <Link
                    to="/pending-tasks"
                    className="dashboard-card"
                >
                    <MdPendingActions
                        size={40}
                        color="#d97706"
                    />
                    <h3>Pending Tasks</h3>
                </Link>

                <Link
                    to="/all-timesheets"
                    className="dashboard-card"
                >
                    <FaClipboardList
                        size={40}
                        color="#2563eb"
                    />
                    <h3>Total Timesheets</h3>
                </Link>

                <Link
                    to="/pending-timesheets"
                    className="dashboard-card"
                >
                    <FaClipboardList
                        size={40}
                        color="#d97706"
                    />
                    <h3>Pending Timesheets</h3>
                    {/* <p>{dashboard.pendingTimesheets}</p> */}
                </Link>

                <Link
                    to="/all-leaves"
                    className="dashboard-card"
                >
                    <FaCalendarAlt
                        size={40}
                        color="#2563eb"
                    />
                    <h3>Total Leave</h3>
                </Link>

                <Link
                    to="/pending-leaves"
                    className="dashboard-card"
>
                    <BiCalendarCheck
                        size={40}
                        color="#d97706"
                    />
                    <h3>Pending Leave</h3>
                </Link>

            </div>

        </div>

    );
}

export default AdminDashboardPage;