package com.zubair.employeetimesheet.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.EmployeeRequest;

public interface EmployeeRequestRepository
        extends JpaRepository<EmployeeRequest, Long> {

    List<EmployeeRequest> findByStatus(
            String status);

    Optional<EmployeeRequest> findByEmail(
            String email);
}