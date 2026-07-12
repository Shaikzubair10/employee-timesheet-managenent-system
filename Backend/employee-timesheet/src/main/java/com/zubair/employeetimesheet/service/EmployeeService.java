package com.zubair.employeetimesheet.service;

import java.util.List;
import com.zubair.employeetimesheet.entity.Role;
import com.zubair.employeetimesheet.repository.RoleRepository;
import com.zubair.employeetimesheet.dto.TeamLeaderDashboardResponse;

import org.springframework.security.core.context.SecurityContextHolder;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private RoleRepository roleRepository;

    // SAVE
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // GET ALL
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // GET BY ID
    public Employee getEmployeeById(Long id) {

        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));
    }

    // UPDATE
    public Employee updateEmployee(Long id, Employee employee) {

    	Employee existingEmployee =
    	        employeeRepository.findById(id)
    	        .orElseThrow(() ->
    	                new ResourceNotFoundException(
    	                        "Employee Not Found"));

        existingEmployee.setEmployeeName(employee.getEmployeeName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPassword(employee.getPassword());
        existingEmployee.setStatus(employee.getStatus());
        existingEmployee.setShift(employee.getShift());

        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setRole(employee.getRole());

        existingEmployee.setManager(employee.getManager());
        existingEmployee.setTeamLeader(employee.getTeamLeader());

        return employeeRepository.save(existingEmployee);
    }
    // DELETE
    public void deleteEmployee(Long id) {

    	Employee employee =
    	        employeeRepository.findById(id)
    	        .orElseThrow(() ->
    	                new ResourceNotFoundException(
    	                        "Employee Not Found"));

        employeeRepository.delete(employee);
    }
    public long getEmployeeCount() {
        return employeeRepository.count();
    }
    
    public List<Employee> getTeamMembers(
            Long teamLeaderId) {

        return employeeRepository
                .findByTeamLeaderEmployeeId(
                        teamLeaderId);
    }
    
 // GET ALL PENDING EMPLOYEES
    public List<Employee> getPendingEmployees() {

        return employeeRepository.findByStatus(
                "PENDING");
    }
    
    public Employee assignManager(
            Long employeeId,
            Long managerId) {

        Employee employee =
                employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        Employee manager =
                employeeRepository.findById(managerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Manager Not Found"));

        employee.setManager(manager);

        return employeeRepository.save(employee);
    }
    
    public Employee assignTeamLeader(
            Long employeeId,
            Long teamLeaderId) {

        Employee employee =
                employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        Employee teamLeader =
                employeeRepository.findById(teamLeaderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Team Leader Not Found"));

        employee.setTeamLeader(teamLeader);

        return employeeRepository.save(employee);
    }
    
    public List<Employee> getMyTeam(
            Long teamLeaderId) {

        return employeeRepository
                .findByTeamLeaderEmployeeId(
                        teamLeaderId);
    }
    
    
    public List<Employee> getEmployeesByManager(
            Long managerId) {

        return employeeRepository
                .findByManagerEmployeeId(managerId);
    }
    
    public List<Employee> getMyTeamForManager() {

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

        return employeeRepository
                .findByManagerEmployeeId(
                        manager.getEmployeeId());
    }
    
    public TeamLeaderDashboardResponse getTeamLeaderDashboard(Long teamLeaderId) {

        TeamLeaderDashboardResponse response =
                new TeamLeaderDashboardResponse();

        response.setTotalTeamMembers(
                employeeRepository.countByTeamLeaderEmployeeId(teamLeaderId));

        return response;
    }
    
    public Employee promoteToTeamLeader(
            Long employeeId) {

        Employee employee =
                employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        Role role =
                roleRepository.findByRoleName("TEAM_LEADER")
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role Not Found"));

        employee.setRole(role);

        return employeeRepository.save(employee);
    }
    
    public Employee promoteToManager(
            Long employeeId) {

        Employee employee =
                employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        Role role =
                roleRepository.findByRoleName("MANAGER")
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role Not Found"));

        employee.setRole(role);

        return employeeRepository.save(employee);
    }
    
    public Employee demoteToTeamLeader(
            Long employeeId) {

        Employee employee =
                employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        Role role =
                roleRepository.findByRoleName("TEAM_LEADER")
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role Not Found"));

        employee.setRole(role);

        return employeeRepository.save(employee);
    }
    
    public Employee demoteToEmployee(
            Long employeeId) {

        Employee employee =
                employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        Role role =
                roleRepository.findByRoleName("EMPLOYEE")
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role Not Found"));

        employee.setRole(role);

        return employeeRepository.save(employee);
    }
}