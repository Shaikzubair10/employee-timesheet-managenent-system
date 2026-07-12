package com.zubair.employeetimesheet.controller;

import java.util.List;
import com.zubair.employeetimesheet.dto.DashboardReportResponse;
import com.zubair.employeetimesheet.dto.EmployeeFullReportResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.dto.EmployeeHoursReport;
import com.zubair.employeetimesheet.entity.Leave;
import com.zubair.employeetimesheet.entity.Task;
import com.zubair.employeetimesheet.entity.Timesheet;
import com.zubair.employeetimesheet.service.ReportService;

@RestController
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    // EMPLOYEE HOURS REPORT
    @GetMapping("/employee/{employeeId}/hours")
    public ResponseEntity<EmployeeHoursReport>
    getEmployeeHoursReport(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                reportService.getEmployeeHoursReport(
                        employeeId));
    }

    // EMPLOYEE TIMESHEETS
    @GetMapping("/employee/{employeeId}/timesheets")
    public ResponseEntity<List<Timesheet>>
    getEmployeeTimesheets(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                reportService.getEmployeeTimesheets(
                        employeeId));
    }

    // PENDING TIMESHEETS
    @GetMapping("/timesheets/pending")
    public ResponseEntity<List<Timesheet>>
    getPendingTimesheets() {

        return ResponseEntity.ok(
                reportService.getPendingTimesheets());
    }

    // PENDING LEAVES
    @GetMapping("/leaves/pending")
    public ResponseEntity<List<Leave>>
    getPendingLeaves() {

        return ResponseEntity.ok(
                reportService.getPendingLeaves());
    }

    // PENDING TASKS
    @GetMapping("/tasks/pending")
    public ResponseEntity<List<Task>>
    getPendingTasks() {

        return ResponseEntity.ok(
                reportService.getPendingTasks());
    }

    // EMPLOYEE LEAVES
    @GetMapping("/employee/{employeeId}/leaves")
    public ResponseEntity<List<Leave>>
    getEmployeeLeaves(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                reportService.getEmployeeLeaves(
                        employeeId));
    }

    // EMPLOYEE TASKS
    @GetMapping("/employee/{employeeId}/tasks")
    public ResponseEntity<List<Task>>
    getEmployeeTasks(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                reportService.getEmployeeTasks(
                        employeeId));
    }
    
    
 // DASHBOARD REPORT
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardReportResponse>
    getDashboardReport() {

        return ResponseEntity.ok(
                reportService.getDashboardReport());
    }
    
    
    @GetMapping("/employee/{employeeId}/full-report")
    public ResponseEntity<EmployeeFullReportResponse>
    getEmployeeFullReport(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                reportService.getEmployeeFullReport(
                        employeeId));
    }
    
    @GetMapping("/teamleader/dashboard")
    public ResponseEntity<DashboardReportResponse>
    getTeamLeaderDashboardReport() {

        return ResponseEntity.ok(
                reportService.getTeamLeaderDashboardReport());
    }
    
    
    
    @GetMapping("/manager/dashboard")
    public ResponseEntity<DashboardReportResponse>
    getManagerDashboardReport() {

        return ResponseEntity.ok(
                reportService.getManagerDashboardReport());
    }
}