package com.zubair.employeetimesheet.service;

import org.springframework.beans.factory.annotation.Autowired;
import com.zubair.employeetimesheet.dto.ManagerDashboardResponse;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.dto.DashboardResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.repository.EmployeeRepository;
import com.zubair.employeetimesheet.dto.TeamLeaderDashboardResponse;
import com.zubair.employeetimesheet.dto.EmployeeDashboardResponse;

@Service
public class DashboardService {
	
	@Autowired
	private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private TimesheetService timesheetService;

    @Autowired
    private TaskService taskService;

    @Autowired
    private LeaveService leaveService;

    private DashboardResponse buildDashboard() {

        DashboardResponse response =
                new DashboardResponse();

        response.setTotalEmployees(
                employeeService.getEmployeeCount());

        response.setTotalTimesheets(
                timesheetService.getTimesheetCount());

        response.setPendingTimesheets(
                timesheetService.getPendingTimesheetCount());

        response.setTotalTasks(
                taskService.getTaskCount());

        response.setPendingTasks(
                taskService.getPendingTaskCount());

        response.setTotalLeaves(
                leaveService.getLeaveCount());

        response.setPendingLeaves(
                leaveService.getPendingLeaveCount());

        return response;
    }

    public DashboardResponse getAdminDashboard() {
        return buildDashboard();
    }

    public DashboardResponse getManagerDashboard() {
        return buildDashboard();
    }

    public DashboardResponse getTeamLeaderDashboard() {
        return buildDashboard();
    }

    public DashboardResponse getEmployeeDashboard() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        DashboardResponse response =
                buildDashboard();

        response.setTotalEmployees(0);

        response.setTotalTasks(
                (int) taskService.getTaskCountByEmployee(
                        employee.getEmployeeId()));

        response.setPendingTasks(
                (int) taskService.getPendingTaskCountByEmployee(
                        employee.getEmployeeId()));

        response.setTotalTimesheets(
                (int) timesheetService.getTimesheetCountByEmployee(
                        employee.getEmployeeId()));

        response.setTotalLeaves(
                (int) leaveService.getLeaveCountByEmployee(
                        employee.getEmployeeId()));

        response.setPendingLeaves(
                (int) leaveService.getPendingLeaveCountByEmployee(
                        employee.getEmployeeId()));

        return response;
    }
    public ManagerDashboardResponse getManagerDashboardData() {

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

        ManagerDashboardResponse response =
                new ManagerDashboardResponse();

        response.setTotalEmployees(
                employeeRepository
                        .findByManagerEmployeeId(
                                manager.getEmployeeId())
                        .size());

        response.setPendingTimesheets(
                timesheetService
                        .getPendingTimesheetCount());

        response.setPendingLeaves(
                leaveService
                        .getPendingLeaveCount());

        response.setTotalTasks(
                taskService
                        .getTaskCount());

        response.setTotalTeamLeaders(0);

        return response;
    }
    
    public TeamLeaderDashboardResponse getTeamLeaderDashboardData() {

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

        TeamLeaderDashboardResponse response =
                new TeamLeaderDashboardResponse();

        response.setTotalTeamMembers(
                employeeRepository
                        .countByTeamLeaderEmployeeId(
                                teamLeader.getEmployeeId()));

        response.setPendingTimesheets(
                timesheetService.getPendingTimesheetCount());

        response.setTotalTasks(
                taskService.getTaskCountByEmployee(
                        teamLeader.getEmployeeId()));

        response.setPendingTasks(
                taskService.getPendingTaskCountByEmployee(
                        teamLeader.getEmployeeId()));

        response.setCompletedTasks(
                taskService.getCompletedTaskCountByEmployee(
                        teamLeader.getEmployeeId()));
        return response;
    }
    
    public EmployeeDashboardResponse getEmployeeDashboardData() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        EmployeeDashboardResponse response =
                new EmployeeDashboardResponse();

        response.setMyTasks(
                taskService.getTaskCountByEmployee(
                        employee.getEmployeeId()));

        response.setPendingTasks(
                taskService.getPendingTaskCountByEmployee(
                        employee.getEmployeeId()));

        response.setCompletedTasks(
                taskService.getCompletedTaskCountByEmployee(
                        employee.getEmployeeId()));

        response.setMyTimesheets(
                timesheetService.getTimesheetCountByEmployee(
                        employee.getEmployeeId()));

        response.setMyLeaves(
                leaveService.getLeaveCountByEmployee(
                        employee.getEmployeeId()));

        response.setPendingLeaves(
                leaveService.getPendingLeaveCountByEmployee(
                        employee.getEmployeeId()));

        return response;
    }
}