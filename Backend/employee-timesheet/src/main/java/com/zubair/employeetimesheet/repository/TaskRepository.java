package com.zubair.employeetimesheet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.Task;

public interface TaskRepository
        extends JpaRepository<Task, Long> {

    List<Task> findByAssignedToEmployeeId(
            Long employeeId);

    List<Task> findByStatus(
            String status);

    long countByStatus(
            String status);

    long countByAssignedToEmployeeId(
            Long employeeId);

    long countByAssignedToEmployeeIdAndStatus(
            Long employeeId,
            String status);
    
    long countByAssignedToEmployeeIdAndStatusIn(
            Long employeeId,
            java.util.List<String> status);
    
    long countByAssignedToEmployeeIdIn(
            List<Long> employeeIds);

    long countByAssignedToEmployeeIdInAndStatus(
            List<Long> employeeIds,
            String status);

    long countByAssignedToEmployeeIdInAndStatusIn(
            List<Long> employeeIds,
            List<String> status);
    
    List<Task> findByStatusIn(List<String> status);

    
}