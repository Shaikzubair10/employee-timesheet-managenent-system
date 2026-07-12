package com.zubair.employeetimesheet.repository;

import java.time.LocalDate;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.Timesheet;

public interface TimesheetRepository
extends JpaRepository<Timesheet, Long> {

List<Timesheet> findByEmployeeEmployeeId(Long employeeId);

List<Timesheet> findByWorkDate(LocalDate workDate);

long countByStatus(String status);

List<Timesheet> findByEmployeeTeamLeaderEmployeeId(
    Long teamLeaderId);

List<Timesheet> findByStatus(String status);

long countByEmployeeEmployeeId(Long employeeId);

List<Timesheet> findByStatusIn(
        List<String> statuses);

long countByEmployeeEmployeeIdIn(
        List<Long> employeeIds);

long countByEmployeeEmployeeIdInAndStatus(
        List<Long> employeeIds,
        String status);

long countByStatusIn(List<String> statuses);
}

