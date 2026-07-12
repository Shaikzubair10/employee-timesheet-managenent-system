package com.zubair.employeetimesheet.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.Employee;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(
            String email);

    List<Employee> findByStatus(
            String status);

    List<Employee> findByTeamLeaderEmployeeId(
            Long teamLeaderId);
    
    List<Employee> findByManagerEmployeeId(
            Long managerId);
    
    long countByTeamLeaderEmployeeId(Long teamLeaderId);
    
   
}