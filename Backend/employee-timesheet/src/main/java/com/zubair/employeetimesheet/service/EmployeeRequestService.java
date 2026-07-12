package com.zubair.employeetimesheet.service;

import java.util.List;
import com.zubair.employeetimesheet.entity.Department;
import com.zubair.employeetimesheet.repository.DepartmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.entity.EmployeeRequest;
import com.zubair.employeetimesheet.entity.Role;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.repository.EmployeeRepository;
import com.zubair.employeetimesheet.repository.EmployeeRequestRepository;
import com.zubair.employeetimesheet.repository.RoleRepository;

@Service
public class EmployeeRequestService {

    @Autowired
    private EmployeeRequestRepository employeeRequestRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private DepartmentRepository departmentRepository;

    // CREATE REQUEST
    public EmployeeRequest saveRequest(
            EmployeeRequest request) {

        request.setStatus("PENDING");

        return employeeRequestRepository.save(request);
    }

    // GET PENDING REQUESTS
    public List<EmployeeRequest> getPendingRequests() {

        return employeeRequestRepository
                .findByStatus("PENDING");
    }

    // GET REQUEST BY ID
    public EmployeeRequest getRequestById(
            Long id) {

        return employeeRequestRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Request Not Found"));
    }

 // APPROVE REQUEST
    public String approveRequest(Long id) {

        EmployeeRequest request =
                employeeRequestRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Request Not Found"));

        request.setStatus("APPROVED");

        employeeRequestRepository.save(request);

        Employee employee = new Employee();

        employee.setEmployeeName(
                request.getEmployeeName());

        employee.setEmail(
                request.getEmail());

        employee.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        employee.setStatus("ACTIVE");

        employee.setPhoneNumber(
                request.getPhoneNumber());

        employee.setDesignation(
                request.getDesignation());

        employee.setShift("GENERAL");

        Role role =
                roleRepository
                        .findById(request.getRoleId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Role Not Found"));

        employee.setRole(role);

        Department department =
                departmentRepository
                        .findById(request.getDepartmentId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Department Not Found"));

        employee.setDepartment(department);

        employeeRepository.save(employee);

        return "Request Approved Successfully";
    }

    // REJECT REQUEST
    public String rejectRequest(
            Long id) {

        EmployeeRequest request =
                employeeRequestRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Request Not Found"));

        request.setStatus("REJECTED");

        employeeRequestRepository.save(request);

        return "Request Rejected Successfully";
    }

    // GET ALL REQUESTS
    public List<EmployeeRequest> getAllRequests() {

        return employeeRequestRepository.findAll();
    }
}