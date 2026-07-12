package com.zubair.employeetimesheet.service;

import java.time.LocalDate;

import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import org.springframework.security.core.context.SecurityContextHolder;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.repository.EmployeeRepository;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Leave;
import com.zubair.employeetimesheet.repository.LeaveRepository;

@Service
public class LeaveService {

@Autowired
private LeaveRepository leaveRepository;

@Autowired
private EmployeeRepository employeeRepository;

@Autowired
private EmailService emailService;

@Autowired
private NotificationService notificationService;

public Leave saveLeave(Leave leave) {
	leave.setStatus("PENDING");
    return leaveRepository.save(leave);
}
public long getLeaveCount() {
    return leaveRepository.count();
}

public List<Leave> getAllLeaves() {
    return leaveRepository.findAll();
}

public Leave getLeaveById(Long id) {

    return leaveRepository.findById(id)
    		.orElseThrow(() ->
            new ResourceNotFoundException(
                    "Leave Not Found"));
}
public Leave updateLeave(Long id, Leave leave) {

    Leave existingLeave =
            leaveRepository.findById(id)
            .orElseThrow(() ->
            new ResourceNotFoundException(
                    "Leave Not Found"));

    existingLeave.setLeaveType(leave.getLeaveType());
    existingLeave.setStartDate(leave.getStartDate());
    existingLeave.setEndDate(leave.getEndDate());
    existingLeave.setReason(leave.getReason());
    existingLeave.setStatus(leave.getStatus());
    existingLeave.setEmployee(leave.getEmployee());
    existingLeave.setApprovedBy(leave.getApprovedBy());

    return leaveRepository.save(existingLeave);
}

public void deleteLeave(Long id) {

    Leave leave =
            leaveRepository.findById(id)
            .orElseThrow(() ->
            new ResourceNotFoundException(
                    "Leave Not Found"));

    leaveRepository.delete(leave);
}

public long getPendingLeaveCount() {
    return leaveRepository.countByStatus("PENDING");
}

public List<Leave> getLeavesByEmployee(
        Long employeeId) {

    return leaveRepository
            .findByEmployeeEmployeeId(employeeId);
}

public List<Leave> getPendingLeaves() {

    return leaveRepository
            .findByStatus("PENDING");
}

public String approveLeave(Long id) {

    Leave leave = leaveRepository.findById(id)
    		.orElseThrow(() ->
            new ResourceNotFoundException(
                    "Leave Not Found"));

    leave.setStatus("APPROVED");
    leave.setApprovedDate(LocalDate.now());

    String email =
            SecurityContextHolder.getContext()
                    .getAuthentication()
                    .getName();

    Employee manager =
            employeeRepository
                    .findByEmail(email)
                    .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Manager Not Found"));

    leave.setApprovedBy(manager);

    leaveRepository.save(leave);
    notificationService.createNotification(
            leave.getEmployee(),
            "Your leave request has been approved.");
    emailService.sendEmail(
            leave.getEmployee().getEmail(),
            "Leave Approved",
            "Your leave request has been approved by "
                    + manager.getEmployeeName());

    return "Leave Approved Successfully";
}


public String rejectLeave(Long id) {

    Leave leave = leaveRepository.findById(id)
    		.orElseThrow(() ->
            new ResourceNotFoundException(
                    "Leave Not Found"));

    leave.setStatus("REJECTED");
    leave.setApprovedDate(LocalDate.now());

    String email =
            SecurityContextHolder.getContext()
                    .getAuthentication()
                    .getName();

    Employee manager =
            employeeRepository
                    .findByEmail(email)
                    .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Manager Not Found"));

    leave.setApprovedBy(manager);

    leaveRepository.save(leave);
    
    notificationService.createNotification(
            leave.getEmployee(),
            "Your leave request has been rejected.");

    emailService.sendEmail(
            leave.getEmployee().getEmail(),
            "Leave Rejected",
            "Your leave request has been rejected by "
                    + manager.getEmployeeName());

    return "Leave Rejected Successfully";
}

public long getLeaveCountByEmployee(
        Long employeeId) {

    return leaveRepository
            .countByEmployeeEmployeeId(
                    employeeId);
}

public long getPendingLeaveCountByEmployee(
        Long employeeId) {

    return leaveRepository
            .countByEmployeeEmployeeIdAndStatus(
                    employeeId,
                    "PENDING");
}

public List<Leave> getMyLeaves() {

    String email =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();

    Employee employee =
            employeeRepository
                    .findByEmail(email)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Employee Not Found"));

    return leaveRepository.findByEmployeeEmployeeId(
            employee.getEmployeeId());
}

public List<Leave> getTeamLeaves() {

    String email =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();

    Employee teamLeader =
            employeeRepository
                    .findByEmail(email)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Team Leader Not Found"));

    return leaveRepository
            .findByEmployeeTeamLeaderEmployeeId(
                    teamLeader.getEmployeeId());
}

public List<Leave> getManagerLeaves() {

    String email = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getName();

    Employee manager = employeeRepository
            .findByEmail(email)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Manager Not Found"));

    return leaveRepository.findByEmployeeManagerEmployeeId(
            manager.getEmployeeId());
}

public long getLeaveCountByEmployees(
        List<Long> employeeIds) {

    return leaveRepository
            .countByEmployeeEmployeeIdIn(
                    employeeIds);
}

public long getPendingLeaveCountByEmployees(
        List<Long> employeeIds) {

    return leaveRepository
            .countByEmployeeEmployeeIdInAndStatus(
                    employeeIds,
                    "PENDING");
}

public long getApprovedLeaveCountByEmployees(
        List<Long> employeeIds) {

    return leaveRepository
            .countByEmployeeEmployeeIdInAndStatus(
                    employeeIds,
                    "APPROVED");
}

public long getRejectedLeaveCountByEmployees(
        List<Long> employeeIds) {

    return leaveRepository
            .countByEmployeeEmployeeIdInAndStatus(
                    employeeIds,
                    "REJECTED");
}



}
