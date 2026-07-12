package com.zubair.employeetimesheet.service;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.repository.EmployeeRepository;

@Service
public class ManagerService {

    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private TimesheetService timesheetService;

    public List<Employee> getPendingEmployees() {

        return employeeRepository.findByStatus(
                "PENDING");
    }
    
    
    public String approveEmployee(Long id) {

        Employee employee =
                employeeRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Employee Not Found"));

        employee.setStatus("ACTIVE");

        employeeRepository.save(employee);

        return "Employee Approved Successfully";
    }
    
    public String rejectEmployee(Long id) {

        Employee employee =
                employeeRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Employee Not Found"));

        employee.setStatus("REJECTED");

        employeeRepository.save(employee);

        return "Employee Rejected Successfully";
    }
    
    public String approveTimesheet(Long id) {

        return timesheetService
                .approveTimesheet(id);
    }
    
    public String rejectTimesheet(Long id) {

        return timesheetService
                .rejectTimesheet(id);
    }
}