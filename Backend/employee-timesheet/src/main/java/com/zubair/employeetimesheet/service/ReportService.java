package com.zubair.employeetimesheet.service;

import java.util.ArrayList;
import java.util.List;


import org.springframework.security.core.context.SecurityContextHolder;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.dto.DashboardReportResponse;
import com.zubair.employeetimesheet.dto.EmployeeFullReportResponse;
import com.zubair.employeetimesheet.repository.EmployeeRepository;
import com.zubair.employeetimesheet.repository.LeaveRepository;
import com.zubair.employeetimesheet.repository.TaskRepository;
import com.zubair.employeetimesheet.repository.TimesheetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.dto.EmployeeHoursReport;
import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.entity.Leave;
import com.zubair.employeetimesheet.entity.Timesheet;
import com.zubair.employeetimesheet.entity.Task;

@Service
public class ReportService {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private TimesheetService timesheetService;
    
    @Autowired
    private LeaveService leaveService;
    
    @Autowired
    private TaskService taskService;
    
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TimesheetRepository timesheetRepository;

    @Autowired
    private LeaveRepository leaveRepository;
    
    public EmployeeHoursReport getEmployeeHoursReport(
            Long employeeId) {

        Employee employee =
                employeeService.getEmployeeById(employeeId);

        Double totalHours =
                timesheetService.getTotalHours(employeeId);

        EmployeeHoursReport report =
                new EmployeeHoursReport();

        report.setEmployeeId(employee.getEmployeeId());
        report.setEmployeeName(employee.getEmployeeName());
        report.setTotalHours(totalHours);

        return report;
    }
    
    public List<Timesheet> getEmployeeTimesheets(
            Long employeeId) {

        return timesheetService
                .getTimesheetsByEmployee(employeeId);
    }
    
    public List<Timesheet> getPendingTimesheets() {

        return timesheetService
                .getPendingTimesheets();
    }
    
    public List<Leave> getPendingLeaves() {

        return leaveService.getPendingLeaves();
    }
    
    public List<Task> getPendingTasks() {

        return taskService.getTasksByStatus("ASSIGNED");
    }
    
    public List<Leave> getEmployeeLeaves(
            Long employeeId) {

        return leaveService
                .getLeavesByEmployee(employeeId);
    }
    
    public List<Task> getEmployeeTasks(
            Long employeeId) {

        return taskService
                .getTasksByEmployee(employeeId);
    }
    
    public DashboardReportResponse getDashboardReport() {

        DashboardReportResponse report = new DashboardReportResponse();

        report.setTotalEmployees(employeeRepository.count());

        report.setTotalTasks(taskRepository.count());

        report.setPendingTasks(taskRepository.countByStatus("ASSIGNED"));

        report.setTotalTimesheets(timesheetRepository.count());

        report.setPendingTimesheets(timesheetRepository.countByStatus("SUBMITTED"));

        report.setApprovedTimesheets(timesheetRepository.countByStatus("APPROVED"));

        report.setRejectedTimesheets(timesheetRepository.countByStatus("REJECTED"));

        report.setTotalLeaveRequests(leaveRepository.count());

        return report;
    }
    
    
    public EmployeeFullReportResponse getEmployeeFullReport(
            Long employeeId) {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Employee loggedInEmployee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        String role =
                loggedInEmployee
                        .getRole()
                        .getRoleName();

        Employee employee =
                employeeService.getEmployeeById(employeeId);

        // ================= TEAM LEADER =================

        if ("TEAM_LEADER".equals(role)) {

            boolean allowed =
                    employee.getEmployeeId().equals(
                            loggedInEmployee.getEmployeeId());

            if (!allowed &&
                    employee.getTeamLeader() != null) {

                allowed =
                        employee.getTeamLeader()
                                .getEmployeeId()
                                .equals(
                                        loggedInEmployee.getEmployeeId());
            }

            if (!allowed) {

                throw new ResourceNotFoundException(
                        "You are not allowed to view this employee report");
            }
        }

        // ================= MANAGER =================

        if ("MANAGER".equals(role)) {

            boolean allowed =
                    employee.getEmployeeId().equals(
                            loggedInEmployee.getEmployeeId());

            if (!allowed &&
                    employee.getManager() != null) {

                allowed =
                        employee.getManager()
                                .getEmployeeId()
                                .equals(
                                        loggedInEmployee.getEmployeeId());
            }

            if (!allowed) {

                throw new ResourceNotFoundException(
                        "You are not allowed to view this employee report");
            }
        }

        EmployeeFullReportResponse report =
                new EmployeeFullReportResponse();

        report.setEmployeeId(employee.getEmployeeId());

        report.setEmployeeName(employee.getEmployeeName());

        report.setTotalHours(
                timesheetService.getTotalHours(employeeId));

        report.setTotalTasks(
                taskService.getTaskCountByEmployee(employeeId));

        report.setPendingTasks(
                taskService.getPendingTaskCountByEmployee(employeeId));

        report.setCompletedTasks(
                taskService.getCompletedTaskCountByEmployee(employeeId));

        report.setTotalLeaves(
                leaveService.getLeavesByEmployee(employeeId).size());

        return report;
    }
    
    public DashboardReportResponse
    getTeamLeaderDashboardReport() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Employee teamLeader =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Team Leader Not Found"));

        List<Employee> teamMembers =
                employeeRepository.findByTeamLeaderEmployeeId(
                        teamLeader.getEmployeeId());

        List<Long> employeeIds =
                new ArrayList<>();

        // Include Team Leader
        employeeIds.add(teamLeader.getEmployeeId());

        // Include Team Members
        for (Employee employee : teamMembers) {

            employeeIds.add(employee.getEmployeeId());

        }

        DashboardReportResponse report =
                new DashboardReportResponse();

        report.setTotalEmployees(employeeIds.size());

        report.setTotalTasks(
                taskService.getTaskCountByEmployees(employeeIds));

        report.setPendingTasks(
                taskService.getPendingTaskCountByEmployees(employeeIds));

        report.setTotalTimesheets(
                timesheetService.getTimesheetCountByEmployees(
                        employeeIds));

        report.setPendingTimesheets(
                timesheetService.getPendingTimesheetCountByEmployees(
                        employeeIds));

        report.setApprovedTimesheets(
                timesheetService.getApprovedTimesheetCountByEmployees(
                        employeeIds));

        report.setRejectedTimesheets(
                timesheetService.getRejectedTimesheetCountByEmployees(
                        employeeIds));

        report.setTotalLeaveRequests(
                leaveService.getLeaveCountByEmployees(
                        employeeIds));

        return report;
    }
    
    public DashboardReportResponse
    getManagerDashboardReport() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Employee manager =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Manager Not Found"));

        List<Employee> employees =
                employeeRepository
                        .findByManagerEmployeeId(
                                manager.getEmployeeId());

        List<Long> employeeIds =
                new ArrayList<>();

        // Include Manager
        employeeIds.add(manager.getEmployeeId());

        // Include Employees under Manager
        for (Employee employee : employees) {

            employeeIds.add(
                    employee.getEmployeeId());

        }

        DashboardReportResponse report =
                new DashboardReportResponse();

        report.setTotalEmployees(
                employeeIds.size());

        report.setTotalTasks(
                taskService.getTaskCountByEmployees(
                        employeeIds));

        report.setPendingTasks(
                taskService.getPendingTaskCountByEmployees(
                        employeeIds));

        report.setTotalTimesheets(
                timesheetService
                        .getTimesheetCountByEmployees(
                                employeeIds));

        report.setPendingTimesheets(
                timesheetService
                        .getPendingTimesheetCountByEmployees(
                                employeeIds));

        report.setApprovedTimesheets(
                timesheetService
                        .getApprovedTimesheetCountByEmployees(
                                employeeIds));

        report.setRejectedTimesheets(
                timesheetService
                        .getRejectedTimesheetCountByEmployees(
                                employeeIds));

        report.setTotalLeaveRequests(
                leaveService
                        .getLeaveCountByEmployees(
                                employeeIds));

        return report;
    }
}