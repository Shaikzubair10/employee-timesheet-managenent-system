package com.zubair.employeetimesheet.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.entity.EmployeeRequest;
import com.zubair.employeetimesheet.service.EmployeeRequestService;

@RestController
@RequestMapping("/requests")
public class EmployeeRequestController {

    @Autowired
    private EmployeeRequestService employeeRequestService;

    // CREATE REQUEST
    @PostMapping
    public ResponseEntity<EmployeeRequest> createRequest(
            @Valid @RequestBody EmployeeRequest request) {

        return ResponseEntity.ok(
                employeeRequestService.saveRequest(request));
    }

    // GET PENDING REQUESTS
    @GetMapping("/pending")
    public ResponseEntity<List<EmployeeRequest>> getPendingRequests() {

        return ResponseEntity.ok(
                employeeRequestService.getPendingRequests());
    }

    // GET REQUEST BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeRequest> getRequestById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeRequestService.getRequestById(id));
    }

    // APPROVE REQUEST
    @PutMapping("/{id}/approve")
    public ResponseEntity<String> approveRequest(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeRequestService.approveRequest(id));
    }

    // REJECT REQUEST
    @PutMapping("/{id}/reject")
    public ResponseEntity<String> rejectRequest(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeRequestService.rejectRequest(id));
    }
}