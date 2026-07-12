import React, { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";

import {
    FaTasks,
    FaClipboardList,
    FaCheckCircle,
    FaCalendarAlt
} from "react-icons/fa";

import { MdPendingActions } from "react-icons/md";
import { BiCalendarCheck } from "react-icons/bi";

import { getManagerDashboard } from "../services/dashboardService";
import "../styles/ManagerDashboard.css";

function ManagerDashboardPage() {

    const [dashboard, setDashboard] = useState(null);

    const navigate = useNavigate();

    const employeeName =
        localStorage.getItem("employeeName");

    useEffect(() => {
        loadDashboard();
    }, []);

    const loadDashboard = async () => {

        try {

            const data = await getManagerDashboard();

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

                <Link to="/submit-timesheet">
                    Submit Timesheet
                </Link>

                <Link to="/apply-leave">
                    Apply Leave
                </Link>

                <Link to="/manager-timesheet-approval">
                    Timesheet Approval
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

            {/* Row 1 */}

            <div className="dashboard-grid">

                <Link
                    to="/my-tasks"
                    className="dashboard-card"
                >
                    <FaTasks
                        size={40}
                        color="#2563eb"
                    />

                    <h3>My Tasks</h3>

                </Link>

                <Link
                    to="/my-tasks?status=PENDING"
                    className="dashboard-card"
                >
                    <MdPendingActions
                        size={40}
                        color="#d97706"
                    />

                    <h3>Pending Tasks</h3>

                </Link>

                <Link
                    to="/my-tasks?status=COMPLETED"
                    className="dashboard-card"
                >
                    <FaCheckCircle
                        size={40}
                        color="#22c55e"
                    />

                    <h3>Completed Tasks</h3>

                </Link>

                <Link
                    to="/my-timesheets"
                    className="dashboard-card"
                >
                    <FaClipboardList
                        size={40}
                        color="#2563eb"
                    />

                    <h3>My Timesheets</h3>

                </Link>

            </div>

            <br />

            {/* Row 2 */}

            <div className="dashboard-grid">

                <Link
                    to="/my-leaves"
                    className="dashboard-card"
                >
                    <FaCalendarAlt
                        size={40}
                        color="#2563eb"
                    />

                    <h3>My Leaves</h3>

                </Link>

                <Link
                    to="/my-leaves?status=PENDING"
                    className="dashboard-card"
                >
                    <BiCalendarCheck
                        size={40}
                        color="#d97706"
                    />

                    <h3>Pending Leaves</h3>

                </Link>

                <Link
                    to="/leave-approval"
                    className="dashboard-card"
                >
                    <FaCalendarAlt
                        size={40}
                        color="#8b5cf6"
                    />

                    <h3>Approve Leaves</h3>

                    {/* <p>{dashboard.pendingLeaves}</p> */}

                </Link>

                <Link
                    to="/create-task"
                    className="dashboard-card"
                >
                    <FaTasks
                        size={40}
                        color="#2563eb"
                    />

                    <h3>Create Task</h3>

                </Link>

            </div>

        </div>

    );
}

export default ManagerDashboardPage;