package com.zubair.employeetimesheet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.zubair.employeetimesheet.dto.ManagerDashboardResponse;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zubair.employeetimesheet.dto.DashboardResponse;
import com.zubair.employeetimesheet.service.DashboardService;
import com.zubair.employeetimesheet.dto.TeamLeaderDashboardResponse;
import com.zubair.employeetimesheet.dto.EmployeeDashboardResponse;

@RestController
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    
    @GetMapping("/dashboard/admin")
    public ResponseEntity<DashboardResponse>
    getAdminDashboard() {

        return ResponseEntity.ok(
                dashboardService.getAdminDashboard());
    }
    
    @GetMapping("/dashboard/manager-new")
    public ResponseEntity<ManagerDashboardResponse>
    getManagerDashboardData() {

        return ResponseEntity.ok(
                dashboardService.getManagerDashboardData());
    }
    
    @GetMapping("/dashboard/teamleader")
    public ResponseEntity<DashboardResponse>
    getTeamLeaderDashboard() {

        return ResponseEntity.ok(
                dashboardService.getTeamLeaderDashboard());
    }
    
    @GetMapping("/dashboard/employee")
    public ResponseEntity<DashboardResponse>
    getEmployeeDashboard() {

        return ResponseEntity.ok(
                dashboardService.getEmployeeDashboard());
    }
    
    @GetMapping("/dashboard/teamleader-new")
    public ResponseEntity<TeamLeaderDashboardResponse>
    getTeamLeaderDashboardData() {

        return ResponseEntity.ok(
                dashboardService.getTeamLeaderDashboardData());
    }
    
    @GetMapping("/dashboard/employee-new")
    public ResponseEntity<EmployeeDashboardResponse>
    getEmployeeDashboardData() {

        return ResponseEntity.ok(
                dashboardService.getEmployeeDashboardData());
    }
}