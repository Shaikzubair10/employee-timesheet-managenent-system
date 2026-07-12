package com.zubair.employeetimesheet.service;

import java.time.LocalDate;

import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import org.springframework.security.core.context.SecurityContextHolder;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.repository.EmployeeRepository;

import java.util.List;
import com.zubair.employeetimesheet.dto.SubmitTimesheetRequest;
import com.zubair.employeetimesheet.entity.Task;
import com.zubair.employeetimesheet.repository.TaskRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Timesheet;
import com.zubair.employeetimesheet.repository.TimesheetRepository;

@Service
public class TimesheetService {

    @Autowired
    private TimesheetRepository timesheetRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private EmailService emailService;
    
    @Autowired
    private NotificationService notificationService;

    public Timesheet saveTimesheet(
            SubmitTimesheetRequest request) {

        String email =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName();

        Employee employee =
                employeeRepository.findByEmail(email)
                        .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        Task task =
                taskRepository.findById(
                        request.getTaskId())
                        .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task Not Found"));

        Timesheet timesheet = new Timesheet();

        timesheet.setEmployee(employee);

        timesheet.setTask(task);

        timesheet.setWorkDate(
                request.getWorkDate());

        timesheet.setHoursWorked(
                request.getHoursWorked());

        timesheet.setTaskDescription(
                request.getTaskDescription());

        timesheet.setStatus("SUBMITTED");

        return timesheetRepository.save(timesheet);
    }

    public List<Timesheet> getAllTimesheets() {
        return timesheetRepository.findAll();
    }

    public Timesheet getTimesheetById(Long id) {

        return timesheetRepository.findById(id)
        		.orElseThrow(() ->
                new ResourceNotFoundException(
                        "Timesheet Not Found"));
    }

    public Timesheet updateTimesheet(Long id, Timesheet timesheet) {

        Timesheet existing =
                timesheetRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Timesheet Not Found"));

        existing.setWorkDate(timesheet.getWorkDate());
        existing.setHoursWorked(timesheet.getHoursWorked());
        existing.setTaskDescription(timesheet.getTaskDescription());
        existing.setEmployee(timesheet.getEmployee());

        return timesheetRepository.save(existing);
    }

    public void deleteTimesheet(Long id) {

        Timesheet timesheet =
                timesheetRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Timesheet Not Found"));

        timesheetRepository.delete(timesheet);
    }
    
    public List<Timesheet> getTimesheetsByEmployee(Long employeeId) {
        return timesheetRepository.findByEmployeeEmployeeId(employeeId);
    }

    public List<Timesheet> getTimesheetsByDate(LocalDate date) {
        return timesheetRepository.findByWorkDate(date);
    }

    public Double getTotalHours(Long employeeId) {

        List<Timesheet> timesheets =
                timesheetRepository.findByEmployeeEmployeeId(employeeId);

        return timesheets.stream()
                .mapToDouble(Timesheet::getHoursWorked)
                .sum();
    }
    
    public long getTimesheetCount() {
        return timesheetRepository.count();
    }
    
    public List<Timesheet> getPendingTimesheets() {

        return timesheetRepository
                .findByStatusIn(
                        java.util.Arrays.asList(
                                "SUBMITTED",
                                "REJECTED"));
    }
    
    public List<Timesheet> getTeamTimesheets(
            Long teamLeaderId) {

        return timesheetRepository
                .findByEmployeeTeamLeaderEmployeeId(
                        teamLeaderId);
    }
    
    
    
    public String approveTimesheet(Long id) {

        Timesheet timesheet =
                timesheetRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Timesheet Not Found"));
        if (!"SUBMITTED".equals(timesheet.getStatus())) {

            throw new RuntimeException(
                    "Timesheet already processed");
        }

        timesheet.setStatus("APPROVED");

        timesheet.setApprovedDate(
                LocalDate.now());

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

        timesheet.setApprovedBy(manager);   // <-- ADD THIS

        timesheetRepository.save(timesheet);
        
        notificationService.createNotification(
                timesheet.getEmployee(),
                "Your timesheet has been approved.");

        emailService.sendEmail(
                timesheet.getEmployee().getEmail(),
                "Timesheet Approved",
                "Your timesheet has been approved by "
                        + manager.getEmployeeName());

        return "Timesheet Approved Successfully";
    }
    
    public String rejectTimesheet(Long id) {

        Timesheet timesheet =
                timesheetRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Timesheet Not Found"));
        if (!"SUBMITTED".equals(timesheet.getStatus())) {

            throw new RuntimeException(
                    "Timesheet already processed");
        }

        timesheet.setStatus("REJECTED");

        timesheet.setApprovedDate(
                LocalDate.now());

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

        timesheet.setApprovedBy(manager);   // <-- ADD THIS

        timesheetRepository.save(timesheet);
        
        notificationService.createNotification(
                timesheet.getEmployee(),
                "Your timesheet has been rejected.");

        emailService.sendEmail(
                timesheet.getEmployee().getEmail(),
                "Timesheet Rejected",
                "Your timesheet has been rejected by "
                        + manager.getEmployeeName());

        return "Timesheet Rejected Successfully";
    }
    
    public long getTimesheetCountByEmployee(
            Long employeeId) {

        return timesheetRepository
                .countByEmployeeEmployeeId(
                        employeeId);
    }
    
    public long getTimesheetCountByEmployees(
            List<Long> employeeIds) {

        return timesheetRepository
                .countByEmployeeEmployeeIdIn(
                        employeeIds);
    }

    public long getPendingTimesheetCountByEmployees(
            List<Long> employeeIds) {

        return timesheetRepository
                .countByEmployeeEmployeeIdInAndStatus(
                        employeeIds,
                        "SUBMITTED");
    }
       

    public long getApprovedTimesheetCountByEmployees(
            List<Long> employeeIds) {

        return timesheetRepository
                .countByEmployeeEmployeeIdInAndStatus(
                        employeeIds,
                        "APPROVED");
    }

    public long getRejectedTimesheetCountByEmployees(
            List<Long> employeeIds) {

        return timesheetRepository
                .countByEmployeeEmployeeIdInAndStatus(
                        employeeIds,
                        "REJECTED");
    }
    
    public long getPendingTimesheetCount() {

        return timesheetRepository.countByStatusIn(
                java.util.Arrays.asList(
                        "SUBMITTED",
                        "REJECTED"));
    }
    
}