package com.zubair.employeetimesheet.controller;

import java.util.List;
import com.zubair.employeetimesheet.dto.SubmitTimesheetRequest;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.entity.Timesheet;
import com.zubair.employeetimesheet.service.TimesheetService;

@RestController
@RequestMapping("/timesheets")
public class TimesheetController {

    @Autowired
    private TimesheetService timesheetService;

    @PostMapping
    public ResponseEntity<Timesheet> saveTimesheet(
            @Valid @RequestBody SubmitTimesheetRequest request) {

        return ResponseEntity.ok(
                timesheetService.saveTimesheet(request));
    }
    
    @GetMapping
    public ResponseEntity<List<Timesheet>> getAllTimesheets() {

        return ResponseEntity.ok(
                timesheetService.getAllTimesheets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Timesheet> getTimesheetById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                timesheetService.getTimesheetById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Timesheet> updateTimesheet(
            @PathVariable Long id,
            @Valid @RequestBody Timesheet timesheet) {

        return ResponseEntity.ok(
                timesheetService.updateTimesheet(id, timesheet));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTimesheet(
            @PathVariable Long id) {

        timesheetService.deleteTimesheet(id);

        return ResponseEntity.ok(
                "Timesheet Deleted Successfully");
    }
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Timesheet>>
    getTimesheetsByEmployee(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                timesheetService.getTimesheetsByEmployee(employeeId));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Timesheet>>
    getTimesheetsByDate(
            @PathVariable String date) {

        return ResponseEntity.ok(
                timesheetService.getTimesheetsByDate(
                        java.time.LocalDate.parse(date)));
    }

    @GetMapping("/employee/{employeeId}/total-hours")
    public ResponseEntity<Double> getTotalHours(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                timesheetService.getTotalHours(employeeId));
    }
    
    @GetMapping("/count")
    public ResponseEntity<Long> getTimesheetCount() {

        return ResponseEntity.ok(
                timesheetService.getTimesheetCount());
    }
    
    @GetMapping("/pending-count")
    public ResponseEntity<Long> getPendingTimesheetCount() {

        return ResponseEntity.ok(
                timesheetService.getPendingTimesheetCount());
    }
    
    @GetMapping("/teamleader/{teamLeaderId}")
    public ResponseEntity<List<Timesheet>>
    getTeamTimesheets(
            @PathVariable Long teamLeaderId) {

        return ResponseEntity.ok(
                timesheetService.getTeamTimesheets(teamLeaderId));
    }
    
    @GetMapping("/pending")
    public ResponseEntity<List<Timesheet>>
    getPendingTimesheets() {

        return ResponseEntity.ok(
                timesheetService.getPendingTimesheets());
    }
    
    @PutMapping("/approve/{id}")
    public ResponseEntity<String> approveTimesheet(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                timesheetService.approveTimesheet(id));
    }
    
    @PutMapping("/reject/{id}")
    public ResponseEntity<String> rejectTimesheet(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                timesheetService.rejectTimesheet(id));
    }
}