package com.zubair.employeetimesheet.controller;

import java.util.List;

import com.zubair.employeetimesheet.dto.TeamLeaderDashboardResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // CREATE
    @PostMapping
    public ResponseEntity<Employee> saveEmployee(
            @Valid @RequestBody Employee employee) {

        Employee savedEmployee =
                employeeService.saveEmployee(employee);

        return ResponseEntity.ok(savedEmployee);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllEmployees());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id) {

        Employee employee =
                employeeService.getEmployeeById(id);

        return ResponseEntity.ok(employee);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {

        Employee updatedEmployee =
                employeeService.updateEmployee(id, employee);

        return ResponseEntity.ok(updatedEmployee);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.ok(
                "Employee Deleted Successfully");
    }

    // COUNT
    @GetMapping("/count")
    public ResponseEntity<Long> getEmployeeCount() {

        return ResponseEntity.ok(
                employeeService.getEmployeeCount());
    }

    // TEAM MEMBERS
    @GetMapping("/team-members/{teamLeaderId}")
    public ResponseEntity<List<Employee>> getTeamMembers(
            @PathVariable Long teamLeaderId) {

        return ResponseEntity.ok(
                employeeService.getTeamMembers(
                        teamLeaderId));
    }
    
 // GET PENDING EMPLOYEES
    @GetMapping("/pending")
    public ResponseEntity<List<Employee>> getPendingEmployees() {

        return ResponseEntity.ok(
                employeeService.getPendingEmployees());
    }
    
    
    @PutMapping("/{employeeId}/assign-manager/{managerId}")
    public ResponseEntity<Employee> assignManager(
            @PathVariable Long employeeId,
            @PathVariable Long managerId) {

        return ResponseEntity.ok(
                employeeService.assignManager(
                        employeeId,
                        managerId));
    }
    
    
    @PutMapping("/{employeeId}/assign-teamleader/{teamLeaderId}")
    public ResponseEntity<Employee> assignTeamLeader(
            @PathVariable Long employeeId,
            @PathVariable Long teamLeaderId) {

        return ResponseEntity.ok(
                employeeService.assignTeamLeader(
                        employeeId,
                        teamLeaderId));
    }
    
    
    @GetMapping("/teamleader/my-team/{teamLeaderId}")
    public ResponseEntity<List<Employee>> getMyTeam(
            @PathVariable Long teamLeaderId) {

        return ResponseEntity.ok(
                employeeService.getMyTeam(
                        teamLeaderId));
    }
    
    
    @GetMapping("/employees/manager/my-team/{managerId}")
    public ResponseEntity<List<Employee>>
    getEmployeesByManager(
            @PathVariable Long managerId) {

        return ResponseEntity.ok(
                employeeService
                        .getEmployeesByManager(managerId));
    }
    
    
    @GetMapping("/manager/my-team")
    public ResponseEntity<List<Employee>>
    getMyTeamForManager() {

        return ResponseEntity.ok(
                employeeService
                        .getMyTeamForManager());
    }
    
    @GetMapping("/teamleader/dashboard/{teamLeaderId}")
    public TeamLeaderDashboardResponse getTeamLeaderDashboard(
            @PathVariable Long teamLeaderId,
            Authentication authentication) {

        System.out.println(authentication.getAuthorities());

        return employeeService.getTeamLeaderDashboard(teamLeaderId);
    }
    
    
    @PutMapping("/{employeeId}/promote/teamleader")
    public ResponseEntity<Employee> promoteToTeamLeader(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                employeeService.promoteToTeamLeader(
                        employeeId));
    }
    
    @PutMapping("/{employeeId}/promote/manager")
    public ResponseEntity<Employee> promoteToManager(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                employeeService.promoteToManager(
                        employeeId));
    }
    
    @PutMapping("/{employeeId}/demote/teamleader")
    public ResponseEntity<Employee> demoteToTeamLeader(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                employeeService.demoteToTeamLeader(
                        employeeId));
    }
    
    @PutMapping("/{employeeId}/demote/employee")
    public ResponseEntity<Employee> demoteToEmployee(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                employeeService.demoteToEmployee(
                        employeeId));
    }
}