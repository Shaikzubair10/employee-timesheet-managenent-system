import { BrowserRouter, Routes, Route } from "react-router-dom";

import LoginPage from "../pages/LoginPage";
import SignupPage from "../pages/SignupPage";
import ForgotPasswordPage from "../pages/ForgotPasswordPage";

import AdminDashboardPage from "../pages/AdminDashboardPage";
import ManagerDashboardPage from "../pages/ManagerDashboardPage";
import TeamLeaderDashboardPage from "../pages/TeamLeaderDashboardPage";
import EmployeeDashboardPage from "../pages/EmployeeDashboardPage";

import MyTimesheetsPage from "../pages/MyTimesheetsPage";
import ManagerTimesheetApprovalPage from "../pages/ManagerTimesheetApprovalPage";

import CreateTaskPage from "../pages/CreateTaskPage";
import MyTaskPage from "../pages/MyTaskPage";
import SubmitTimesheetPage from "../pages/SubmitTimesheetPage";

import ApplyLeavePage from "../pages/ApplyLeavePage";
import MyLeavesPage from "../pages/MyLeavespage";
import LeaveApprovalPage from "../pages/LeaveApprovalPage";

import ReportPage from "../pages/ReportPage";
import ProfilePage from "../pages/ProfilePage";
import ChangePasswordPage from "../pages/ChangePasswordPage";
import NotificationPage from "../pages/NotificationPage";

import TeamLeavesPage from "../pages/TeamLeavesPages";
import ManagerLeavesPage from "../pages/ManagerLeavesPage";

import RoleManagementPage from "../pages/RoleManagementPage";
import EmployeeRequestPage from "../pages/EmployeeRequestPage";
import AllTasksPage from "../pages/AllTasksPage";
import PendingTasksPage from "../pages/PendingTasksPage";
import AllTimesheetsPage from "../pages/AllTimesheetsPage";
import PendingTimesheetsPage from "../pages/PendingTimesheetsPage";
import AllLeavesPage from "../pages/AllLeavesPage";
import PendingLeavesPage from "../pages/PendingLeavesPages";

function AppRoutes() {

    return (

        <BrowserRouter>

            <Routes>

                <Route
                    path="/"
                    element={<LoginPage />}
                />

                <Route
                    path="/signup"
                    element={<SignupPage />}
                />

                <Route
                    path="/forgot-password"
                    element={<ForgotPasswordPage />}
                />

                <Route
                    path="/admin-dashboard"
                    element={<AdminDashboardPage />}
                />

                <Route
                    path="/manager-dashboard"
                    element={<ManagerDashboardPage />}
                />

                <Route
                    path="/teamleader-dashboard"
                    element={<TeamLeaderDashboardPage />}
                />

                <Route
                    path="/employee-dashboard"
                    element={<EmployeeDashboardPage />}
                />

                <Route
                    path="/my-timesheets"
                    element={<MyTimesheetsPage />}
                />

                <Route
                    path="/manager-timesheet-approval"
                    element={<ManagerTimesheetApprovalPage />}
                />

                <Route
                    path="/create-task"
                    element={<CreateTaskPage />}
                />

                <Route
                    path="/my-tasks"
                    element={<MyTaskPage />}
                />

                <Route
                    path="/submit-timesheet"
                    element={<SubmitTimesheetPage />}
                />

                <Route
                    path="/apply-leave"
                    element={<ApplyLeavePage />}
                />

                <Route
                    path="/my-leaves"
                    element={<MyLeavesPage />}
                />

                <Route
                    path="/leave-approval"
                    element={<LeaveApprovalPage />}
                />

                <Route
                    path="/reports"
                    element={<ReportPage />}
                />

                <Route
                    path="/profile"
                    element={<ProfilePage />}
                />

                <Route
                    path="/change-password"
                    element={<ChangePasswordPage />}
                />

                <Route
                    path="/notifications"
                    element={<NotificationPage />}
                />

                <Route
                    path="/team-leaves"
                    element={<TeamLeavesPage />}
                />

                <Route
                    path="/manager-leaves"
                    element={<ManagerLeavesPage />}
                />

                <Route
                    path="/role-management"
                    element={<RoleManagementPage />}
                />
                <Route
                    path="/employee-requests"
                    element={<EmployeeRequestPage />}
                />
                <Route
                    path="/all-tasks"
                    element={<AllTasksPage />}
                />
                <Route
                    path="/pending-tasks"
                    element={<PendingTasksPage />}
                />
                <Route
                    path="/all-timesheets"
                    element={<AllTimesheetsPage />}
                />
                <Route
                    path="/pending-timesheets"
                    element={<PendingTimesheetsPage />}
                />
                <Route
                    path="/all-leaves"
                    element={<AllLeavesPage />}
                />

                <Route
                    path="/pending-leaves"
                    element={<PendingLeavesPage />}
                />
                

            </Routes>

        </BrowserRouter>

    );
}

export default AppRoutes;