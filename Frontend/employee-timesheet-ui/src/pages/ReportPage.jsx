import React, { useEffect, useState } from "react";
import {
    getDashboardReport,
    getTeamLeaderDashboardReport,
    getManagerDashboardReport,
    getEmployeeFullReport
} from "../services/reportService";
import "../styles/ReportPage.css";

function ReportPage() {

    const [report, setReport] = useState(null);
    const [employeeId, setEmployeeId] = useState("");
    const [employeeReport, setEmployeeReport] = useState(null);

    useEffect(() => {

        loadReport();

    }, []);

    const loadReport = async () => {

    try {

        const role = localStorage.getItem("role");

        let data;

        if (role === "TEAM_LEADER") {

            data = await getTeamLeaderDashboardReport();

        } else if (role === "MANAGER") {

            data = await getManagerDashboardReport();

        } else {

            // ADMIN
            data = await getDashboardReport();

        }

        setReport(data);

    } catch (error) {

        console.error(error);

        setEmployeeReport(null);

        alert("Unable to load report.");
    }
};

    const loadEmployeeReport = async () => {

        if (!employeeId) {

            alert("Enter Employee ID");

            return;
        }

        try {

            const data =
                await getEmployeeFullReport(employeeId);

            setEmployeeReport(data);

        } catch (error) {

            console.error(error);

            setEmployeeReport(null);

            alert("Employee Not Found");
        }
    };

    if (!report) {

        return <h2>Loading...</h2>;
    }

    return (

        <div className="report-container">

            <h1 className="report-title">
                Dashboard Report
            </h1>

            <div className="employee-report-search">

                <input
                    type="number"
                    placeholder="Enter Employee ID"
                    value={employeeId}
                    onChange={(e) =>
                        setEmployeeId(e.target.value)
                    }
                />

                <button
                    onClick={loadEmployeeReport}
                >
                    Get Employee Report
                </button>

            </div>

            {
                employeeReport && (

                    <div className="employee-report-card">

                        <h2>Employee Hours Report</h2>

                        <p>
                            <strong>Employee ID:</strong>
                            {employeeReport.employeeId}
                        </p>

                        <p>
                            <strong>Employee Name:</strong>
                            {employeeReport.employeeName}
                        </p>

                        <p>
                            <strong>Total Hours:</strong>
                            {employeeReport.totalHours}
                        </p>

                        <p>
                            <strong>Total Tasks:</strong>
                            {employeeReport.totalTasks}
                        </p>

                        <p>
                            <strong>Completed Tasks:</strong>
                            {employeeReport.completedTasks}
                        </p>

                        <p>
                            <strong>Pending Tasks:</strong>
                            {employeeReport.pendingTasks}
                        </p>

                        <p>
                            <strong>Total Leaves:</strong>
                            {employeeReport.totalLeaves}
                        </p>

                    </div>

                )
            }

            <div className="report-grid">

                <div className="report-card">
                    <h3>Total Employees</h3>
                    <p>{report.totalEmployees}</p>
                </div>

                <div className="report-card">
                    <h3>Total Tasks</h3>
                    <p>{report.totalTasks}</p>
                </div>

                <div className="report-card">
                    <h3>Pending Tasks</h3>
                    <p>{report.pendingTasks}</p>
                </div>

                <div className="report-card">
                    <h3>Total Timesheets</h3>
                    <p>{report.totalTimesheets}</p>
                </div>

                <div className="report-card">
                    <h3>Pending Timesheets</h3>
                    <p>{report.pendingTimesheets}</p>
                </div>

                <div className="report-card">
                    <h3>Approved Timesheets</h3>
                    <p>{report.approvedTimesheets}</p>
                </div>

                <div className="report-card">
                    <h3>Rejected Timesheets</h3>
                    <p>{report.rejectedTimesheets}</p>
                </div>

                <div className="report-card">
                    <h3>Total Leave Requests</h3>
                    <p>{report.totalLeaveRequests}</p>
                </div>

            </div>

        </div>

    );
}

export default ReportPage;