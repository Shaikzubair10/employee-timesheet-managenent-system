package com.zubair.employeetimesheet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.Leave;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    long countByStatus(String status);

    List<Leave> findByEmployeeEmployeeId(Long employeeId);

    List<Leave> findByEmployeeTeamLeaderEmployeeId(Long teamLeaderId);

    List<Leave> findByStatus(String status);

    long countByEmployeeEmployeeId(Long employeeId);

    long countByEmployeeEmployeeIdAndStatus(
            Long employeeId,
            String status);
    List<Leave> findByEmployeeManagerEmployeeId(Long managerId);
    
    long countByEmployeeEmployeeIdIn(
            List<Long> employeeIds);

    long countByEmployeeEmployeeIdInAndStatus(
            List<Long> employeeIds,
            String status);
}
