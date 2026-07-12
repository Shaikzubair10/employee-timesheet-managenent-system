package com.zubair.employeetimesheet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.entity.Timesheet;
import com.zubair.employeetimesheet.service.ManagerService;
import com.zubair.employeetimesheet.service.TimesheetService;

@RestController
@RequestMapping("/manager")
public class ManagerController {

    @Autowired
    private ManagerService managerService;

    @Autowired
    private TimesheetService timesheetService;

    // PENDING EMPLOYEES
    @GetMapping("/pending-employees")
    public ResponseEntity<List<Employee>> getPendingEmployees() {

        return ResponseEntity.ok(
                managerService.getPendingEmployees());
    }

    // APPROVE EMPLOYEE
    @PutMapping("/approve/{id}")
    public ResponseEntity<String> approveEmployee(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                managerService.approveEmployee(id));
    }

    // REJECT EMPLOYEE
    @PutMapping("/reject/{id}")
    public ResponseEntity<String> rejectEmployee(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                managerService.rejectEmployee(id));
    }

    // ALL TIMESHEETS
    @GetMapping("/all-timesheets")
    public ResponseEntity<List<Timesheet>> getAllTimesheets() {

        return ResponseEntity.ok(
                timesheetService.getAllTimesheets());
    }

    // APPROVE TIMESHEET
    @PutMapping("/approve-timesheet/{id}")
    public ResponseEntity<String> approveTimesheet(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                managerService.approveTimesheet(id));
    }

    // REJECT TIMESHEET
    @PutMapping("/reject-timesheet/{id}")
    public ResponseEntity<String> rejectTimesheet(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                managerService.rejectTimesheet(id));
    }
}